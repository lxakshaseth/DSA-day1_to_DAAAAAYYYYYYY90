package leetcode;

/**
 * LeetCode 234: Palindrome Linked List
 * https://leetcode.com/problems/palindrome-linked-list/
 *
 * Given the head of a singly linked list, return true if it is a palindrome or false otherwise.
 * Follow up: Could you do it in O(n) time and O(1) space?
 */
public class p234 {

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
     * Fast & Slow Pointers + In-Place Second-Half Reversal (with original list restoration).
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) auxiliary space
     */
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }

        // 1. Find the end of the first half using fast & slow pointers
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse the second half in-place
        ListNode secondHalfStart = reverseList(slow.next);

        // 3. Compare first half and reversed second half
        ListNode p1 = head;
        ListNode p2 = secondHalfStart;
        boolean result = true;
        while (p2 != null) {
            if (p1.val != p2.val) {
                result = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // 4. Restore the original list structure
        slow.next = reverseList(secondHalfStart);

        return result;
    }

    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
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

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 234: Palindrome Linked List...");
        p234 solver = new p234();

        // Test 1: Even palindrome [1, 2, 2, 1] -> true
        ListNode list1 = buildList(new int[]{1, 2, 2, 1});
        assert solver.isPalindrome(list1) : "Expected true for [1, 2, 2, 1]";
        // Verify original list was restored
        assert list1.val == 1 && list1.next.val == 2 && list1.next.next.val == 2 && list1.next.next.next.val == 1
            : "List structure was not restored!";
        System.out.println("Test 1: [1, 2, 2, 1] -> true & restored (Passed)");

        // Test 2: Non-palindrome [1, 2] -> false
        ListNode list2 = buildList(new int[]{1, 2});
        assert !solver.isPalindrome(list2) : "Expected false for [1, 2]";
        System.out.println("Test 2: [1, 2] -> false (Passed)");

        // Test 3: Odd palindrome [1, 2, 3, 2, 1] -> true
        ListNode list3 = buildList(new int[]{1, 2, 3, 2, 1});
        assert solver.isPalindrome(list3) : "Expected true for [1, 2, 3, 2, 1]";
        System.out.println("Test 3: [1, 2, 3, 2, 1] -> true (Passed)");

        // Test 4: Odd non-palindrome [1, 2, 3, 4, 1] -> false
        ListNode list4 = buildList(new int[]{1, 2, 3, 4, 1});
        assert !solver.isPalindrome(list4) : "Expected false for [1, 2, 3, 4, 1]";
        System.out.println("Test 4: [1, 2, 3, 4, 1] -> false (Passed)");

        // Test 5: Single node & empty
        assert solver.isPalindrome(new ListNode(7)) : "Expected true for single node";
        assert solver.isPalindrome(null) : "Expected true for null";
        System.out.println("Test 5: Single node & empty -> true (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
