package leetcode;

/**
 * LeetCode 209: Minimum Size Subarray Sum
 * https://leetcode.com/problems/minimum-size-subarray-sum/
 *
 * Given an array of positive integers nums and a positive integer target,
 * return the minimal length of a subarray whose sum is greater than or equal to target.
 * If there is no such subarray, return 0 instead.
 */
public class p209 {

    /**
     * Variable-Size Sliding Window.
     *
     * Since all elements are strictly positive, expanding `right` monotonically
     * increases the window sum while shrinking `left` monotonically decreases it.
     *
     * Time Complexity: O(n) amortized (each element enters and leaves the window once)
     * Space Complexity: O(1) auxiliary space
     */
    public int minSubArrayLen(int target, int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int left = 0;
        int windowSum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            windowSum += nums[right];

            while (windowSum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                windowSum -= nums[left++];
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 209: Minimum Size Subarray Sum...");
        p209 solver = new p209();

        // Test 1: target = 7, nums = [2,3,1,2,4,3] -> 2 ([4, 3])
        int res1 = solver.minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3});
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: target=7, [2,3,1,2,4,3] -> " + res1 + " (Passed)");

        // Test 2: target = 4, nums = [1,4,4] -> 1
        int res2 = solver.minSubArrayLen(4, new int[]{1, 4, 4});
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: target=4, [1,4,4] -> " + res2 + " (Passed)");

        // Test 3: target = 11, nums = [1,1,1,1,1,1,1,1] -> 0
        int res3 = solver.minSubArrayLen(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1});
        assert res3 == 0 : "Expected 0, got " + res3;
        System.out.println("Test 3: Unreachable target -> " + res3 + " (Passed)");

        // Test 4: Entire array needed [1,2,3,4,5], target = 15 -> 5
        int res4 = solver.minSubArrayLen(15, new int[]{1, 2, 3, 4, 5});
        assert res4 == 5 : "Expected 5, got " + res4;
        System.out.println("Test 4: Full array match -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
