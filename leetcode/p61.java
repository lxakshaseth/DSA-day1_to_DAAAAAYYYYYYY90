package leetcode;

/**
 * LeetCode 61: Rotate List
 * https://leetcode.com/problems/rotate-list/
 *
 * Given the head of a linked list, rotate the list to the right by k places.
 */
public class p61 {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode() {}

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    /**
     * Circular Ring Linking & Tail Cut.
     *
     * Computes length and tail node in one scan, connects tail to head to form a ring,
     * then advances (length - k % length) steps from tail to find the new tail and break the cycle.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) auxiliary space
     */
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k %= length;
        if (k == 0) {
            return head;
        }

        // Form circular ring
        tail.next = head;

        int stepsToNewTail = length - k;
        ListNode newTail = tail;
        for (int i = 0; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    private static ListNode buildList(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : vals) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static boolean equalsArray(ListNode head, int[] expected) {
        int i = 0;
        while (head != null && i < expected.length) {
            if (head.val != expected[i]) {
                return false;
            }
            head = head.next;
            i++;
        }
        return head == null && i == expected.length;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 61: Rotate List...");
        p61 solver = new p61();

        // Test 1: [1,2,3,4,5], k = 2 -> [4,5,1,2,3]
        ListNode res1 = solver.rotateRight(buildList(new int[]{1, 2, 3, 4, 5}), 2);
        assert equalsArray(res1, new int[]{4, 5, 1, 2, 3}) : "Test 1 failed";
        System.out.println("Test 1: [1,2,3,4,5], k=2 -> [4,5,1,2,3] (Passed)");

        // Test 2: [0,1,2], k = 4 -> [2,0,1]
        ListNode res2 = solver.rotateRight(buildList(new int[]{0, 1, 2}), 4);
        assert equalsArray(res2, new int[]{2, 0, 1}) : "Test 2 failed";
        System.out.println("Test 2: [0,1,2], k=4 -> [2,0,1] (Passed)");

        // Test 3: k is multiple of length [1, 2], k = 2 -> [1, 2]
        ListNode res3 = solver.rotateRight(buildList(new int[]{1, 2}), 2);
        assert equalsArray(res3, new int[]{1, 2}) : "Test 3 failed";
        System.out.println("Test 3: k == length -> [1, 2] (Passed)");

        // Test 4: Empty and single node
        assert solver.rotateRight(null, 5) == null : "Expected null";
        assert equalsArray(solver.rotateRight(new ListNode(7), 100), new int[]{7}) : "Expected [7]";
        System.out.println("Test 4: Empty & single node (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
