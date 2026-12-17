package leetcode;

/**
 * LeetCode 918: Maximum Sum Circular Subarray
 * https://leetcode.com/problems/maximum-sum-circular-subarray/
 *
 * Given a circular integer array nums of length n, return the maximum possible
 * sum of a non-empty subarray of nums.
 */
public class p918 {

    /**
     * Single-Pass Kadane's Max & Min Subarray Complement.
     *
     * Either the optimal subarray lies contiguously within [0..n-1] (maxSum),
     * or it wraps around the end-to-start boundary (totalSum - minSum).
     * When all elements are negative (maxSum < 0), return maxSum directly
     * because (totalSum - minSum == 0) would represent an empty subarray.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int maxSubarraySumCircular(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int totalSum = 0;
        int currMax = 0;
        int maxSum = nums[0];
        int currMin = 0;
        int minSum = nums[0];

        for (int num : nums) {
            currMax = Math.max(currMax + num, num);
            maxSum = Math.max(maxSum, currMax);

            currMin = Math.min(currMin + num, num);
            minSum = Math.min(minSum, currMin);

            totalSum += num;
        }

        return maxSum > 0 ? Math.max(maxSum, totalSum - minSum) : maxSum;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 918: Maximum Sum Circular Subarray...");
        p918 solver = new p918();

        // Test 1: [1, -2, 3, -2] -> 3 (non-wrapping subarray [3])
        int res1 = solver.maxSubarraySumCircular(new int[]{1, -2, 3, -2});
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: [1, -2, 3, -2] -> " + res1 + " (Passed)");

        // Test 2: [5, -3, 5] -> 10 (wrapping subarray [5, 5])
        int res2 = solver.maxSubarraySumCircular(new int[]{5, -3, 5});
        assert res2 == 10 : "Expected 10, got " + res2;
        System.out.println("Test 2: [5, -3, 5] -> " + res2 + " (Passed)");

        // Test 3: All negative [-3, -2, -3] -> -2 (must return single largest negative, not 0)
        int res3 = solver.maxSubarraySumCircular(new int[]{-3, -2, -3});
        assert res3 == -2 : "Expected -2, got " + res3;
        System.out.println("Test 3: [-3, -2, -3] -> " + res3 + " (Passed)");

        // Test 4: Single element [-5] -> -5
        assert solver.maxSubarraySumCircular(new int[]{-5}) == -5 : "Expected -5";
        System.out.println("Test 4: Single negative [-5] -> -5 (Passed)");

        // Test 5: Mixed wrap around [3, -1, 2, -1] -> 4 ([2, -1, 3])
        int res5 = solver.maxSubarraySumCircular(new int[]{3, -1, 2, -1});
        assert res5 == 4 : "Expected 4, got " + res5;
        System.out.println("Test 5: [3, -1, 2, -1] -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
