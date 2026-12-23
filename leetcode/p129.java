package leetcode;

/**
 * LeetCode 129: Sum Root to Leaf Numbers
 * https://leetcode.com/problems/sum-root-to-leaf-numbers/
 *
 * You are given the root of a binary tree containing digits from 0 to 9 only.
 * Each root-to-leaf path represents a number (e.g., 1 -> 2 -> 3 represents 123).
 * Return the total sum of all root-to-leaf numbers.
 */
public class p129 {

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
     * Pre-Order DFS Path Accumulation.
     *
     * Accumulates the base-10 integer along the current path from root to leaf.
     * When a leaf node is reached, returns the formed integer to be summed across subtrees.
     *
     * Time Complexity: O(n) visiting every node once
     * Space Complexity: O(h) recursion stack height
     */
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int currentNumber) {
        if (node == null) {
            return 0;
        }

        int nextNumber = currentNumber * 10 + node.val;

        if (node.left == null && node.right == null) {
            return nextNumber;
        }

        return dfs(node.left, nextNumber) + dfs(node.right, nextNumber);
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 129: Sum Root to Leaf Numbers...");
        p129 solver = new p129();

        // Test 1: [1, 2, 3] -> 12 + 13 = 25
        TreeNode t1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        int res1 = solver.sumNumbers(t1);
        assert res1 == 25 : "Expected 25, got " + res1;
        System.out.println("Test 1: [1, 2, 3] -> " + res1 + " (Passed)");

        // Test 2: [4, 9, 0, 5, 1] -> 495 + 491 + 40 = 1026
        TreeNode t2 = new TreeNode(4,
            new TreeNode(9, new TreeNode(5), new TreeNode(1)),
            new TreeNode(0)
        );
        int res2 = solver.sumNumbers(t2);
        assert res2 == 1026 : "Expected 1026, got " + res2;
        System.out.println("Test 2: [4, 9, 0, 5, 1] -> " + res2 + " (Passed)");

        // Test 3: Skewed tree with zero digits [0, 1] -> 1
        TreeNode t3 = new TreeNode(0, new TreeNode(1), null);
        assert solver.sumNumbers(t3) == 1 : "Expected 1";
        System.out.println("Test 3: Skewed [0, 1] -> 1 (Passed)");

        // Test 4: Single node & null
        assert solver.sumNumbers(new TreeNode(9)) == 9 : "Expected 9";
        assert solver.sumNumbers(null) == 0 : "Expected 0";
        System.out.println("Test 4: Single node & null (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
