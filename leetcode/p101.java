package leetcode;

/**
 * LeetCode 101: Symmetric Tree
 * https://leetcode.com/problems/symmetric-tree/
 *
 * Given the root of a binary tree, check whether it is a mirror of itself
 * (i.e., symmetric around its center).
 */
public class p101 {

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
     * Recursive Mirror Subtree Validation.
     *
     * Time Complexity: O(n) visiting every node once
     * Space Complexity: O(h) recursion stack height
     */
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode t1, TreeNode t2) {
        if (t1 == null && t2 == null) {
            return true;
        }
        if (t1 == null || t2 == null || t1.val != t2.val) {
            return false;
        }
        return isMirror(t1.left, t2.right) && isMirror(t1.right, t2.left);
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 101: Symmetric Tree...");
        p101 solver = new p101();

        // Test 1: [1,2,2,3,4,4,3] -> true
        TreeNode t1 = new TreeNode(1,
            new TreeNode(2, new TreeNode(3), new TreeNode(4)),
            new TreeNode(2, new TreeNode(4), new TreeNode(3))
        );
        assert solver.isSymmetric(t1) : "Expected true for symmetric tree";
        System.out.println("Test 1: [1,2,2,3,4,4,3] -> true (Passed)");

        // Test 2: [1,2,2,null,3,null,3] -> false
        TreeNode t2 = new TreeNode(1,
            new TreeNode(2, null, new TreeNode(3)),
            new TreeNode(2, null, new TreeNode(3))
        );
        assert !solver.isSymmetric(t2) : "Expected false for asymmetric tree";
        System.out.println("Test 2: [1,2,2,null,3,null,3] -> false (Passed)");

        // Test 3: Single node & empty
        assert solver.isSymmetric(new TreeNode(1)) : "Expected true";
        assert solver.isSymmetric(null) : "Expected true";
        System.out.println("Test 3: Single node & null -> true (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
