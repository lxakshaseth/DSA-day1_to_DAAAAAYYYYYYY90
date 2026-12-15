package leetcode;

/**
 * LeetCode 540: Single Element in a Sorted Array
 * https://leetcode.com/problems/single-element-in-a-sorted-array/
 *
 * Given a sorted array consisting of only integers where every element appears
 * exactly twice, except for one element which appears exactly once.
 * Return the single element in O(log n) time and O(1) space.
 */
public class p540 {

    /**
     * Binary Search on Even Index Pairs.
     *
     * Before the single element, every pair starts at an even index (i, i + 1).
     * After the single element, pairs shift to start at odd indices.
     * By aligning mid to an even index and checking nums[mid] == nums[mid + 1],
     * we eliminate half of the remaining search space on each step.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1) auxiliary space
     */
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            // Ensure mid is even so (mid, mid + 1) forms a candidate pair
            if ((mid & 1) == 1) {
                mid--;
            }

            if (nums[mid] == nums[mid + 1]) {
                // Pair is intact: single element must be to the right
                left = mid + 2;
            } else {
                // Pair is broken: single element is at mid or to the left
                right = mid;
            }
        }

        return nums[left];
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 540: Single Element in a Sorted Array...");
        p540 solver = new p540();

        // Test 1: [1,1,2,3,3,4,4,8,8] -> 2
        int res1 = solver.singleNonDuplicate(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8});
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: [1,1,2,3,3,4,4,8,8] -> " + res1 + " (Passed)");

        // Test 2: [3,3,7,7,10,11,11] -> 10
        int res2 = solver.singleNonDuplicate(new int[]{3, 3, 7, 7, 10, 11, 11});
        assert res2 == 10 : "Expected 10, got " + res2;
        System.out.println("Test 2: [3,3,7,7,10,11,11] -> " + res2 + " (Passed)");

        // Test 3: Single element at start [1,2,2,3,3] -> 1
        int res3 = solver.singleNonDuplicate(new int[]{1, 2, 2, 3, 3});
        assert res3 == 1 : "Expected 1, got " + res3;
        System.out.println("Test 3: Unique at index 0 -> " + res3 + " (Passed)");

        // Test 4: Single element at end [1,1,2,2,5] -> 5
        int res4 = solver.singleNonDuplicate(new int[]{1, 1, 2, 2, 5});
        assert res4 == 5 : "Expected 5, got " + res4;
        System.out.println("Test 4: Unique at last index -> " + res4 + " (Passed)");

        // Test 5: Array of length 1 [42] -> 42
        int res5 = solver.singleNonDuplicate(new int[]{42});
        assert res5 == 42 : "Expected 42, got " + res5;
        System.out.println("Test 5: Single element [42] -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
