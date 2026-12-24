package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 117: Populating Next Right Pointers in Each Node II
 * https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/
 *
 * Populate each next pointer to point to its next right node on any binary tree.
 * If there is no next right node, the next pointer should be set to null.
 * Solved iteratively in O(1) extra space.
 */
public class p117 {

    public static class Node {
        public int val;
        public Node left;
        public Node right;
        public Node next;

        public Node() {}

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node left, Node right, Node next) {
            this.val = val;
            this.left = left;
            this.right = right;
            this.next = next;
        }
    }

    /**
     * O(1) Space Iterative Level-by-Level Sentinel Traversal.
     *
     * Uses the already-linked `next` chain of the current level to iterate horizontally
     * while stitching all children onto the next level using a dummy sentinel node.
     *
     * Time Complexity: O(n) visiting each node once
     * Space Complexity: O(1) auxiliary space
     */
    public Node connect(Node root) {
        if (root == null) {
            return null;
        }

        Node dummy = new Node(0);
        Node curr = root;

        while (curr != null) {
            Node tail = dummy;
            dummy.next = null;

            while (curr != null) {
                if (curr.left != null) {
                    tail.next = curr.left;
                    tail = tail.next;
                }
                if (curr.right != null) {
                    tail.next = curr.right;
                    tail = tail.next;
                }
                curr = curr.next;
            }

            curr = dummy.next;
        }

        return root;
    }

    private static List<Integer> readLevelChain(Node levelStart) {
        List<Integer> res = new ArrayList<>();
        Node curr = levelStart;
        while (curr != null) {
            res.add(curr.val);
            curr = curr.next;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 117: Populating Next Right Pointers in Each Node II...");
        p117 solver = new p117();

        // Test 1: [1, 2, 3, 4, 5, null, 7]
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        Node n7 = new Node(7);
        Node n2 = new Node(2, n4, n5, null);
        Node n3 = new Node(3, null, n7, null);
        Node n1 = new Node(1, n2, n3, null);

        solver.connect(n1);
        assert readLevelChain(n1).equals(List.of(1)) : "Level 0 failed";
        assert readLevelChain(n2).equals(List.of(2, 3)) : "Level 1 failed";
        assert readLevelChain(n4).equals(List.of(4, 5, 7)) : "Level 2 failed";
        System.out.println("Test 1: Sparse level linking -> [1], [2,3], [4,5,7] (Passed)");

        // Test 2: Right gap connecting to deep left child
        //        1
        //      /   \
        //     2     3
        //    /       \
        //   4         5
        Node r4 = new Node(4);
        Node r5 = new Node(5);
        Node r2 = new Node(2, r4, null, null);
        Node r3 = new Node(3, null, r5, null);
        Node r1 = new Node(1, r2, r3, null);

        solver.connect(r1);
        assert readLevelChain(r4).equals(List.of(4, 5)) : "Cross-gap link 4->5 failed";
        System.out.println("Test 2: Cross-gap link -> [4, 5] (Passed)");

        // Test 3: Null root
        assert solver.connect(null) == null : "Expected null";
        System.out.println("Test 3: Null root -> null (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
