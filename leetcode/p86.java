package leetcode;

/**
 * LeetCode 86: Partition List
 * https://leetcode.com/problems/partition-list/
 *
 * Given the head of a linked list and a value x, partition it such that all nodes
 * less than x come before nodes greater than or equal to x while preserving relative order.
 */
public class p86 {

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
     * Two-Chain Dummy Head Splitting.
     *
     * Appends nodes < x to the `before` list and nodes >= x to the `after` list,
     * terminates `after.next = null` to avoid cycles, and links `before` to `after`.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public ListNode partition(ListNode head, int x) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode beforeDummy = new ListNode(0);
        ListNode afterDummy = new ListNode(0);
        ListNode before = beforeDummy;
        ListNode after = afterDummy;

        ListNode curr = head;
        while (curr != null) {
            if (curr.val < x) {
                before.next = curr;
                before = curr;
            } else {
                after.next = curr;
                after = curr;
            }
            curr = curr.next;
        }

        after.next = null;
        before.next = afterDummy.next;

        return beforeDummy.next;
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
        System.out.println("Testing LeetCode 86: Partition List...");
        p86 solver = new p86();

        // Test 1: [1,4,3,2,5,2], x = 3 -> [1,2,2,4,3,5]
        ListNode res1 = solver.partition(buildList(new int[]{1, 4, 3, 2, 5, 2}), 3);
        assert equalsArray(res1, new int[]{1, 2, 2, 4, 3, 5}) : "Test 1 failed";
        System.out.println("Test 1: [1,4,3,2,5,2], x=3 -> [1,2,2,4,3,5] (Passed)");

        // Test 2: [2,1], x = 2 -> [1,2]
        ListNode res2 = solver.partition(buildList(new int[]{2, 1}), 2);
        assert equalsArray(res2, new int[]{1, 2}) : "Test 2 failed";
        System.out.println("Test 2: [2,1], x=2 -> [1,2] (Passed)");

        // Test 3: All elements >= x and all elements < x
        ListNode res3 = solver.partition(buildList(new int[]{5, 6, 7}), 3);
        assert equalsArray(res3, new int[]{5, 6, 7}) : "Test 3a failed";
        ListNode res4 = solver.partition(buildList(new int[]{1, 2}), 10);
        assert equalsArray(res4, new int[]{1, 2}) : "Test 3b failed";
        System.out.println("Test 3: Uniform partition cases (Passed)");

        // Test 4: Empty list -> null
        assert solver.partition(null, 0) == null : "Expected null";
        System.out.println("Test 4: Empty list -> null (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
