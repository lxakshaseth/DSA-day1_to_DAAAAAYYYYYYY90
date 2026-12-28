package leetcode;

/**
 * LeetCode 82: Remove Duplicates from Sorted List II
 * https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
 *
 * Given the head of a sorted linked list, delete all nodes that have duplicate numbers,
 * leaving only distinct numbers from the original list.
 */
public class p82 {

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
     * Dummy Head + Predecessor Lookahead Block Skip.
     *
     * Whenever `curr` matches `curr.next`, skips forward past the entire block of
     * equal values and rewires `prev.next` past them; otherwise advances `prev`.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {
            if (curr.next != null && curr.val == curr.next.val) {
                while (curr.next != null && curr.val == curr.next.val) {
                    curr = curr.next;
                }
                prev.next = curr.next;
            } else {
                prev = prev.next;
            }
            curr = curr.next;
        }

        return dummy.next;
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
        System.out.println("Testing LeetCode 82: Remove Duplicates from Sorted List II...");
        p82 solver = new p82();

        // Test 1: [1,2,3,3,4,4,5] -> [1,2,5]
        ListNode res1 = solver.deleteDuplicates(buildList(new int[]{1, 2, 3, 3, 4, 4, 5}));
        assert equalsArray(res1, new int[]{1, 2, 5}) : "Test 1 failed";
        System.out.println("Test 1: [1,2,3,3,4,4,5] -> [1,2,5] (Passed)");

        // Test 2: [1,1,1,2,3] -> [2,3]
        ListNode res2 = solver.deleteDuplicates(buildList(new int[]{1, 1, 1, 2, 3}));
        assert equalsArray(res2, new int[]{2, 3}) : "Test 2 failed";
        System.out.println("Test 2: [1,1,1,2,3] -> [2,3] (Passed)");

        // Test 3: All duplicates [1,1,2,2] -> [] (null)
        ListNode res3 = solver.deleteDuplicates(buildList(new int[]{1, 1, 2, 2}));
        assert res3 == null : "Expected null when all elements duplicated";
        System.out.println("Test 3: All duplicates -> [] (Passed)");

        // Test 4: Consecutive duplicates at tail [1,2,3,3] -> [1,2]
        ListNode res4 = solver.deleteDuplicates(buildList(new int[]{1, 2, 3, 3}));
        assert equalsArray(res4, new int[]{1, 2}) : "Test 4 failed";
        System.out.println("Test 4: Tail duplicates -> [1,2] (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
