package leetcode;

/**
 * LeetCode 530: Minimum Absolute Difference in BST
 * https://leetcode.com/problems/minimum-absolute-difference-in-bst/
 *
 * Given the root of a Binary Search Tree (BST), return the minimum absolute difference
 * between the values of any two different nodes in the tree.
 */
public class p530 {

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

    private TreeNode prev;
    private int minDiff;

    /**
     * In-Order Traversal Adjacent Delta Tracking.
     *
     * Because in-order traversal visits BST nodes in sorted ascending order,
     * the global minimum difference is guaranteed to appear between consecutive nodes.
     *
     * Time Complexity: O(n) visiting every node once
     * Space Complexity: O(h) recursion stack height
     */
    public int getMinimumDifference(TreeNode root) {
        prev = null;
        minDiff = Integer.MAX_VALUE;
        inorder(root);
        return minDiff;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }

        inorder(node.left);

        if (prev != null) {
            minDiff = Math.min(minDiff, node.val - prev.val);
        }
        prev = node;

        inorder(node.right);
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 530: Minimum Absolute Difference in BST...");
        p530 solver = new p530();

        // Test 1: [4,2,6,1,3] -> 1
        TreeNode t1 = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(6)
        );
        int res1 = solver.getMinimumDifference(t1);
        assert res1 == 1 : "Expected 1, got " + res1;
        System.out.println("Test 1: [4,2,6,1,3] -> " + res1 + " (Passed)");

        // Test 2: [1,0,48,null,null,12,49] -> 1 (49 - 48 or 1 - 0)
        TreeNode t2 = new TreeNode(1,
            new TreeNode(0),
            new TreeNode(48, new TreeNode(12), new TreeNode(49))
        );
        int res2 = solver.getMinimumDifference(t2);
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: [1,0,48,null,null,12,49] -> " + res2 + " (Passed)");

        // Test 3: Closest pair across root-successor boundary [236,104,701,null,227,null,911] -> 9 (236 - 227)
        TreeNode t3 = new TreeNode(236,
            new TreeNode(104, null, new TreeNode(227)),
            new TreeNode(701, null, new TreeNode(911))
        );
        int res3 = solver.getMinimumDifference(t3);
        assert res3 == 9 : "Expected 9, got " + res3;
        System.out.println("Test 3: In-order successor delta -> " + res3 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
