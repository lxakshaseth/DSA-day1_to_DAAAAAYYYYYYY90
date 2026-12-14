package leetcode;

/**
 * LeetCode 328: Odd Even Linked List
 * https://leetcode.com/problems/odd-even-linked-list/
 *
 * Given the head of a singly linked list, group all the nodes with odd indices together
 * followed by the nodes with even indices, and return the reordered list.
 * Must run in O(1) extra space complexity and O(n) time complexity.
 */
public class p328 {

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
     * In-Place Odd/Even Pointer Splitting & Concatenation.
     *
     * Maintains two interleaved chains (odd and even) while preserving relative order,
     * then links the tail of the odd chain to evenHead.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;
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
        System.out.println("Testing LeetCode 328: Odd Even Linked List...");
        p328 solver = new p328();

        // Test 1: [1,2,3,4,5] -> [1,3,5,2,4]
        ListNode list1 = buildList(new int[]{1, 2, 3, 4, 5});
        ListNode res1 = solver.oddEvenList(list1);
        assert equalsArray(res1, new int[]{1, 3, 5, 2, 4}) : "Test 1 failed";
        System.out.println("Test 1: [1,2,3,4,5] -> [1,3,5,2,4] (Passed)");

        // Test 2: [2,1,3,5,6,4,7] -> [2,3,6,7,1,5,4]
        ListNode list2 = buildList(new int[]{2, 1, 3, 5, 6, 4, 7});
        ListNode res2 = solver.oddEvenList(list2);
        assert equalsArray(res2, new int[]{2, 3, 6, 7, 1, 5, 4}) : "Test 2 failed";
        System.out.println("Test 2: [2,1,3,5,6,4,7] -> [2,3,6,7,1,5,4] (Passed)");

        // Test 3: Two nodes [1, 2] -> [1, 2]
        ListNode list3 = buildList(new int[]{1, 2});
        assert equalsArray(solver.oddEvenList(list3), new int[]{1, 2}) : "Test 3 failed";
        System.out.println("Test 3: [1,2] -> [1,2] (Passed)");

        // Test 4: Single node & null
        assert solver.oddEvenList(null) == null : "Expected null";
        assert equalsArray(solver.oddEvenList(new ListNode(9)), new int[]{9}) : "Expected [9]";
        System.out.println("Test 4: Single node & null (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
