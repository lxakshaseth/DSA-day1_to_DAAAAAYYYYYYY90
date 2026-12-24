package leetcode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 173: Binary Search Tree Iterator
 * https://leetcode.com/problems/binary-search-tree-iterator/
 *
 * Implement the BSTIterator class that represents an iterator over the in-order
 * traversal of a binary search tree (BST) in average O(1) time and O(h) memory.
 */
public class p173 {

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
     * Controlled Iterative In-Order Stack Traversal.
     *
     * Constructor Time: O(h)
     * next() Time: O(1) amortized (each node pushed and popped once across full traversal)
     * hasNext() Time: O(1)
     * Space Complexity: O(h) where h is the height of the BST
     */
    public static class BSTIterator {
        private final Deque<TreeNode> stack;

        public BSTIterator(TreeNode root) {
            this.stack = new ArrayDeque<>();
            pushLeftChain(root);
        }

        public int next() {
            TreeNode node = stack.pop();
            pushLeftChain(node.right);
            return node.val;
        }

        public boolean hasNext() {
            return !stack.isEmpty();
        }

        private void pushLeftChain(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 173: Binary Search Tree Iterator...");

        // Test 1: [7, 3, 15, null, null, 9, 20] -> [3, 7, 9, 15, 20]
        TreeNode root1 = new TreeNode(7,
            new TreeNode(3),
            new TreeNode(15, new TreeNode(9), new TreeNode(20))
        );
        BSTIterator it1 = new BSTIterator(root1);
        assert it1.next() == 3;
        assert it1.next() == 7;
        assert it1.hasNext();
        assert it1.next() == 9;
        assert it1.hasNext();
        assert it1.next() == 15;
        assert it1.hasNext();
        assert it1.next() == 20;
        assert !it1.hasNext();
        System.out.println("Test 1: [7,3,15,null,null,9,20] -> [3, 7, 9, 15, 20] (Passed)");

        // Test 2: Left-skewed BST [5, 4, null, 3, null, 2, null, 1]
        TreeNode root2 = new TreeNode(5,
            new TreeNode(4,
                new TreeNode(3,
                    new TreeNode(2, new TreeNode(1), null),
                    null),
                null),
            null
        );
        BSTIterator it2 = new BSTIterator(root2);
        List<Integer> collected = new ArrayList<>();
        while (it2.hasNext()) {
            collected.add(it2.next());
        }
        assert collected.equals(List.of(1, 2, 3, 4, 5)) : "Left-skewed failed: " + collected;
        System.out.println("Test 2: Left-skewed BST -> " + collected + " (Passed)");

        // Test 3: Empty tree
        BSTIterator it3 = new BSTIterator(null);
        assert !it3.hasNext() : "Empty BST should have hasNext() == false";
        System.out.println("Test 3: Empty BST -> hasNext() == false (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
