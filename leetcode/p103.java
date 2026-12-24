package leetcode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 103: Binary Tree Zigzag Level Order Traversal
 * https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
 *
 * Given the root of a binary tree, return the zigzag level order traversal of its nodes' values
 * (from left to right, then right to left for the next level and alternate between).
 */
public class p103 {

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
     * Level-Order BFS with Alternating Head/Tail Deque Insertion.
     *
     * Avoids post-level list reversal by prepending (`addFirst`) on right-to-left
     * levels and appending (`addLast`) on left-to-right levels in O(1) time.
     *
     * Time Complexity: O(n) visiting every node once
     * Space Complexity: O(n) for BFS queue and level results
     */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int size = queue.size();
            LinkedList<Integer> level = new LinkedList<>();

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (leftToRight) {
                    level.addLast(node.val);
                } else {
                    level.addFirst(node.val);
                }

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            result.add(level);
            leftToRight = !leftToRight;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 103: Binary Tree Zigzag Level Order Traversal...");
        p103 solver = new p103();

        // Test 1: [3,9,20,null,null,15,7] -> [[3],[20,9],[15,7]]
        TreeNode t1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        List<List<Integer>> res1 = solver.zigzagLevelOrder(t1);
        assert res1.equals(List.of(List.of(3), List.of(20, 9), List.of(15, 7)))
            : "Test 1 failed: " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: 4-level tree checking alternating directions
        //       1
        //     /   \
        //    2     3
        //   / \   / \
        //  4   5 6   7
        TreeNode t2 = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), new TreeNode(5)),
            new TreeNode(3, new TreeNode(6), new TreeNode(7))
        );
        List<List<Integer>> res2 = solver.zigzagLevelOrder(t2);
        assert res2.equals(List.of(List.of(1), List.of(3, 2), List.of(4, 5, 6, 7)))
            : "Test 2 failed: " + res2;
        System.out.println("Test 2: Full 3-level tree -> " + res2 + " (Passed)");

        // Test 3: Single node & null
        assert solver.zigzagLevelOrder(new TreeNode(1)).equals(List.of(List.of(1))) : "Single node failed";
        assert solver.zigzagLevelOrder(null).isEmpty() : "Null root failed";
        System.out.println("Test 3: Single node & null (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
