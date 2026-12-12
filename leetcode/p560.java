package leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 560: Subarray Sum Equals K
 * https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * Given an array of integers nums and an integer k,
 * return the total number of continuous subarrays whose sum equals to k.
 */
public class p560 {

    /**
     * Prefix Sum + Frequency HashMap.
     *
     * Tracks cumulative sums seen so far. If (currentSum - k) appeared c times previously,
     * there are c contiguous subarrays ending at the current index summing to k.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(n) for the prefix frequency map
     */
    public int subarraySum(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Map<Integer, Integer> prefixFreq = new HashMap<>();
        prefixFreq.put(0, 1); // Base case: empty prefix sum of 0

        int currentSum = 0;
        int totalSubarrays = 0;

        for (int num : nums) {
            currentSum += num;
            totalSubarrays += prefixFreq.getOrDefault(currentSum - k, 0);
            prefixFreq.put(currentSum, prefixFreq.getOrDefault(currentSum, 0) + 1);
        }

        return totalSubarrays;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 560: Subarray Sum Equals K...");
        p560 solver = new p560();

        // Test 1: [1, 1, 1], k = 2 -> 2
        int res1 = solver.subarraySum(new int[]{1, 1, 1}, 2);
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: [1, 1, 1], k = 2 -> " + res1 + " (Passed)");

        // Test 2: [1, 2, 3], k = 3 -> 2 ([1, 2] and [3])
        int res2 = solver.subarraySum(new int[]{1, 2, 3}, 3);
        assert res2 == 2 : "Expected 2, got " + res2;
        System.out.println("Test 2: [1, 2, 3], k = 3 -> " + res2 + " (Passed)");

        // Test 3: Negative values & zeroes [1, -1, 0], k = 0 -> 3 ([1,-1], [0], [1,-1,0])
        int res3 = solver.subarraySum(new int[]{1, -1, 0}, 0);
        assert res3 == 3 : "Expected 3, got " + res3;
        System.out.println("Test 3: [1, -1, 0], k = 0 -> " + res3 + " (Passed)");

        // Test 4: Single element matching / non-matching
        assert solver.subarraySum(new int[]{5}, 5) == 1 : "Expected 1";
        assert solver.subarraySum(new int[]{5}, 0) == 0 : "Expected 0";
        System.out.println("Test 4: Single element edge cases (Passed)");

        // Test 5: Multiple zero subarrays [0, 0, 0], k = 0 -> 6
        int res5 = solver.subarraySum(new int[]{0, 0, 0}, 0);
        assert res5 == 6 : "Expected 6, got " + res5;
        System.out.println("Test 5: [0, 0, 0], k = 0 -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
