package leetcode;

/**
 * LeetCode 222: Count Complete Tree Nodes
 * https://leetcode.com/problems/count-complete-tree-nodes/
 *
 * Given the root of a complete binary tree, return the number of the nodes in the tree.
 * Must run in strictly less than O(n) time complexity.
 */
public class p222 {

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode() {}

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    /**
     * Iterative Subtree Height Binary Search.
     *
     * At each node, compares the left-spine height of its right child against (h - 1):
     * - If equal, the left subtree is a full perfect binary tree of size (2^h - 1),
     *   so add 2^h (left subtree + current node) and descend right.
     * - Otherwise, the right subtree is a full perfect binary tree of size (2^(h - 1) - 1),
     *   so add 2^(h - 1) (right subtree + current node) and descend left.
     *
     * Time Complexity: O((log n)^2)
     * Space Complexity: O(1) auxiliary space
     */
    public int countNodes(TreeNode root) {
        int nodes = 0;
        int h = leftSpineHeight(root);

        while (root != null) {
            if (leftSpineHeight(root.right) == h - 1) {
                nodes += (1 << h);
                root = root.right;
            } else {
                nodes += (1 << (h - 1));
                root = root.left;
            }
            h--;
        }

        return nodes;
    }

    private int leftSpineHeight(TreeNode node) {
        int height = -1;
        while (node != null) {
            height++;
            node = node.left;
        }
        return height;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 222: Count Complete Tree Nodes...");
        p222 solver = new p222();

        // Test 1: [1, 2, 3, 4, 5, 6] -> 6
        TreeNode t1 = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), new TreeNode(5)),
            new TreeNode(3, new TreeNode(6), null)
        );
        int res1 = solver.countNodes(t1);
        assert res1 == 6 : "Expected 6, got " + res1;
        System.out.println("Test 1: 6-node complete tree -> " + res1 + " (Passed)");

        // Test 2: Perfect tree [1, 2, 3, 4, 5, 6, 7] -> 7
        TreeNode t2 = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), new TreeNode(5)),
            new TreeNode(3, new TreeNode(6), new TreeNode(7))
        );
        int res2 = solver.countNodes(t2);
        assert res2 == 7 : "Expected 7, got " + res2;
        System.out.println("Test 2: Perfect 7-node tree -> " + res2 + " (Passed)");

        // Test 3: Single node [1] -> 1 & empty null -> 0
        assert solver.countNodes(new TreeNode(1)) == 1 : "Expected 1";
        assert solver.countNodes(null) == 0 : "Expected 0";
        System.out.println("Test 3: Single node & empty tree (Passed)");

        // Test 4: Last level only on left subtree [1, 2, 3, 4] -> 4
        TreeNode t4 = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), null),
            new TreeNode(3)
        );
        int res4 = solver.countNodes(t4);
        assert res4 == 4 : "Expected 4, got " + res4;
        System.out.println("Test 4: 4-node complete tree -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
