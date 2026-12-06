package leetcode;

/**
 * LeetCode 148: Sort List
 * https://leetcode.com/problems/sort-list/
 *
 * Given the head of a linked list, return the list after sorting it in ascending order.
 * Follow up: Can you sort the linked list in O(n log n) time and O(1) memory (constant space)?
 */
public class p148 {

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
     * Bottom-Up Iterative Merge Sort.
     *
     * Repeatedly splits the linked list into sublists of length 1, 2, 4, ...
     * and merges adjacent pairs in-place without recursion stack overhead.
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(1) auxiliary space
     */
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        int length = 0;
        ListNode node = head;
        while (node != null) {
            length++;
            node = node.next;
        }

        ListNode dummy = new ListNode(0, head);

        for (int subLen = 1; subLen < length; subLen <<= 1) {
            ListNode prev = dummy;
            ListNode curr = dummy.next;

            while (curr != null) {
                ListNode head1 = curr;
                ListNode head2 = split(head1, subLen);
                curr = split(head2, subLen);

                prev = merge(head1, head2, prev);
            }
        }

        return dummy.next;
    }

    private ListNode split(ListNode head, int size) {
        if (head == null) {
            return null;
        }
        for (int i = 1; head.next != null && i < size; i++) {
            head = head.next;
        }
        ListNode rest = head.next;
        head.next = null;
        return rest;
    }

    private ListNode merge(ListNode l1, ListNode l2, ListNode prev) {
        ListNode tail = prev;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
        while (tail.next != null) {
            tail = tail.next;
        }
        return tail;
    }

    private static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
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
        System.out.println("Testing LeetCode 148: Sort List...");
        p148 solver = new p148();

        // Test 1: [4, 2, 1, 3] -> [1, 2, 3, 4]
        ListNode list1 = buildList(new int[]{4, 2, 1, 3});
        ListNode res1 = solver.sortList(list1);
        assert equalsArray(res1, new int[]{1, 2, 3, 4}) : "Test 1 failed";
        System.out.println("Test 1: [4, 2, 1, 3] -> [1, 2, 3, 4] (Passed)");

        // Test 2: [-1, 5, 3, 4, 0] -> [-1, 0, 3, 4, 5]
        ListNode list2 = buildList(new int[]{-1, 5, 3, 4, 0});
        ListNode res2 = solver.sortList(list2);
        assert equalsArray(res2, new int[]{-1, 0, 3, 4, 5}) : "Test 2 failed";
        System.out.println("Test 2: [-1, 5, 3, 4, 0] -> [-1, 0, 3, 4, 5] (Passed)");

        // Test 3: Empty and single-node lists
        assert solver.sortList(null) == null : "Expected null for empty list";
        ListNode single = buildList(new int[]{7});
        assert equalsArray(solver.sortList(single), new int[]{7}) : "Single element failed";
        System.out.println("Test 3: Empty and single-node lists (Passed)");

        // Test 4: Duplicates and reverse order [5, 3, 3, 2, 1, 1] -> [1, 1, 2, 3, 3, 5]
        ListNode list4 = buildList(new int[]{5, 3, 3, 2, 1, 1});
        ListNode res4 = solver.sortList(list4);
        assert equalsArray(res4, new int[]{1, 1, 2, 3, 3, 5}) : "Test 4 failed";
        System.out.println("Test 4: Duplicates & reverse order (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
