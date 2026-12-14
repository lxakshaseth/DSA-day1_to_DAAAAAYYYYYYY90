package leetcode;

/**
 * LeetCode 410: Split Array Largest Sum
 * https://leetcode.com/problems/split-array-largest-sum/
 *
 * Given an integer array nums and an integer k, split nums into k non-empty
 * subarrays such that the largest sum of any subarray is minimized.
 * Return the minimized largest sum of the split.
 */
public class p410 {

    /**
     * Binary Search on Answer Space + Greedy Partition Check.
     *
     * Search space lies in [max(nums), sum(nums)]. For a candidate maximum sum limit,
     * greedily pack subarrays without exceeding the limit; if <= k subarrays suffice,
     * the limit is feasible.
     *
     * Time Complexity: O(n * log(sum - max))
     * Space Complexity: O(1) auxiliary space
     */
    public int splitArray(int[] nums, int k) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        long low = 0;
        long high = 0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low < high) {
            long mid = low + (high - low) / 2;
            if (canSplit(nums, k, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private boolean canSplit(int[] nums, int maxSubarrays, long maxAllowedSum) {
        int subarrays = 1;
        long currentSum = 0;

        for (int num : nums) {
            if (currentSum + num > maxAllowedSum) {
                subarrays++;
                currentSum = num;
                if (subarrays > maxSubarrays) {
                    return false;
                }
            } else {
                currentSum += num;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 410: Split Array Largest Sum...");
        p410 solver = new p410();

        // Test 1: nums = [7,2,5,10,8], k = 2 -> 18 ([7,2,5] and [10,8])
        int res1 = solver.splitArray(new int[]{7, 2, 5, 10, 8}, 2);
        assert res1 == 18 : "Expected 18, got " + res1;
        System.out.println("Test 1: [7,2,5,10,8], k = 2 -> " + res1 + " (Passed)");

        // Test 2: nums = [1,2,3,4,5], k = 2 -> 9 ([1,2,3,4]? no [1,2,3]=6 and [4,5]=9)
        int res2 = solver.splitArray(new int[]{1, 2, 3, 4, 5}, 2);
        assert res2 == 9 : "Expected 9, got " + res2;
        System.out.println("Test 2: [1,2,3,4,5], k = 2 -> " + res2 + " (Passed)");

        // Test 3: k = n ([1,4,4], k = 3 -> 4)
        int res3 = solver.splitArray(new int[]{1, 4, 4}, 3);
        assert res3 == 4 : "Expected 4, got " + res3;
        System.out.println("Test 3: [1,4,4], k = 3 -> " + res3 + " (Passed)");

        // Test 4: k = 1 -> entire array sum
        int res4 = solver.splitArray(new int[]{2, 3, 1, 2, 4, 3}, 1);
        assert res4 == 15 : "Expected 15, got " + res4;
        System.out.println("Test 4: k = 1 -> " + res4 + " (Passed)");

        // Test 5: Contains zeroes [0, 0, 0], k = 2 -> 0
        int res5 = solver.splitArray(new int[]{0, 0, 0}, 2);
        assert res5 == 0 : "Expected 0, got " + res5;
        System.out.println("Test 5: [0,0,0], k = 2 -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
