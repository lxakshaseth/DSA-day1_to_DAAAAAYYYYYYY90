package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 114: Flatten Binary Tree to Linked List
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 *
 * Given the root of a binary tree, flatten the tree into a "linked list" in-place:
 * - Uses TreeNode where right points to the next node and left is always null.
 * - Matches pre-order traversal order.
 * Follow up: Flatten in-place with O(1) extra space.
 */
public class p114 {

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
     * Morris-Style Rightmost Predecessor Relinking.
     *
     * For each node with a non-null left subtree, locates the rightmost node (predecessor)
     * in that left subtree, attaches node.right to predecessor.right, shifts node.left
     * into node.right, and clears node.left.
     *
     * Time Complexity: O(n) - Each edge is traversed at most twice.
     * Space Complexity: O(1) auxiliary space.
     */
    public void flatten(TreeNode root) {
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left != null) {
                TreeNode predecessor = curr.left;
                while (predecessor.right != null) {
                    predecessor = predecessor.right;
                }

                predecessor.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }

    private static List<Integer> extractRightChain(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        TreeNode curr = root;
        while (curr != null) {
            assert curr.left == null : "Flattened tree node still has non-null left child!";
            values.add(curr.val);
            curr = curr.right;
        }
        return values;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 114: Flatten Binary Tree to Linked List...");
        p114 solver = new p114();

        // Test 1: [1, 2, 5, 3, 4, null, 6] -> [1, 2, 3, 4, 5, 6]
        TreeNode t1 = new TreeNode(1,
            new TreeNode(2, new TreeNode(3), new TreeNode(4)),
            new TreeNode(5, null, new TreeNode(6))
        );
        solver.flatten(t1);
        List<Integer> res1 = extractRightChain(t1);
        assert res1.equals(List.of(1, 2, 3, 4, 5, 6)) : "Expected [1,2,3,4,5,6], got " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: Left-skewed tree [1, 2, null, 3] -> [1, 2, 3]
        TreeNode t2 = new TreeNode(1, new TreeNode(2, new TreeNode(3), null), null);
        solver.flatten(t2);
        List<Integer> res2 = extractRightChain(t2);
        assert res2.equals(List.of(1, 2, 3)) : "Expected [1,2,3], got " + res2;
        System.out.println("Test 2: Left-skewed -> " + res2 + " (Passed)");

        // Test 3: Single node & null
        TreeNode t3 = new TreeNode(0);
        solver.flatten(t3);
        assert extractRightChain(t3).equals(List.of(0)) : "Single node failed";
        solver.flatten(null);
        System.out.println("Test 3: Single node & null (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
