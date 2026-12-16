package leetcode;

/**
 * LeetCode 334: Increasing Triplet Subsequence
 * https://leetcode.com/problems/increasing-triplet-subsequence/
 *
 * Given an integer array nums, return true if there exists a triple of indices (i, j, k)
 * such that i < j < k and nums[i] < nums[j] < nums[k].
 * Must run in O(n) time and O(1) space.
 */
public class p334 {

    /**
     * Greedy Two-Threshold Tracking.
     *
     * Tracks the smallest seen candidate `first` and the smallest valid second element `second`
     * that is strictly greater than some prior element. Any subsequent value strictly larger
     * than `second` completes an increasing triplet.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public boolean increasingTriplet(int[] nums) {
        if (nums == null || nums.length < 3) {
            return false;
        }

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int num : nums) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
            } else {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 334: Increasing Triplet Subsequence...");
        p334 solver = new p334();

        // Test 1: [1,2,3,4,5] -> true
        assert solver.increasingTriplet(new int[]{1, 2, 3, 4, 5}) : "Expected true";
        System.out.println("Test 1: [1,2,3,4,5] -> true (Passed)");

        // Test 2: [5,4,3,2,1] -> false
        assert !solver.increasingTriplet(new int[]{5, 4, 3, 2, 1}) : "Expected false";
        System.out.println("Test 2: [5,4,3,2,1] -> false (Passed)");

        // Test 3: [2,1,5,0,4,6] -> true (0, 4, 6 or 1, 4, 6)
        assert solver.increasingTriplet(new int[]{2, 1, 5, 0, 4, 6}) : "Expected true";
        System.out.println("Test 3: [2,1,5,0,4,6] -> true (Passed)");

        // Test 4: Non-contiguous with reset first [20,100,10,12,5,13] -> true (10, 12, 13)
        assert solver.increasingTriplet(new int[]{20, 100, 10, 12, 5, 13}) : "Expected true";
        System.out.println("Test 4: [20,100,10,12,5,13] -> true (Passed)");

        // Test 5: Duplicates [1,1,1,1] -> false (strictly increasing required)
        assert !solver.increasingTriplet(new int[]{1, 1, 1, 1}) : "Expected false for equal elements";
        System.out.println("Test 5: [1,1,1,1] -> false (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
