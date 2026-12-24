package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 18: 4Sum
 * https://leetcode.com/problems/4sum/
 *
 * Given an array nums of n integers, return an array of all the unique quadruplets
 * [nums[a], nums[b], nums[c], nums[d]] whose sum equals target.
 */
public class p18 {

    /**
     * Sorting + Two Pointers with Bounds Pruning and Overflow-Safe Arithmetic.
     *
     * Time Complexity: O(n^3)
     * Space Complexity: O(1) auxiliary space (excluding sorting stack and output)
     */
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 4) {
            return result;
        }

        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if ((long) nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3] > target) {
                break;
            }
            if ((long) nums[i] + nums[n - 3] + nums[n - 2] + nums[n - 1] < target) {
                continue;
            }

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                if ((long) nums[i] + nums[j] + nums[j + 1] + nums[j + 2] > target) {
                    break;
                }
                if ((long) nums[i] + nums[j] + nums[n - 2] + nums[n - 1] < target) {
                    continue;
                }

                int left = j + 1;
                int right = n - 1;
                long needed = (long) target - nums[i] - nums[j];

                while (left < right) {
                    long twoSum = (long) nums[left] + nums[right];
                    if (twoSum == needed) {
                        result.add(List.of(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) {
                            left++;
                        }
                        while (left < right && nums[right] == nums[right - 1]) {
                            right--;
                        }
                        left++;
                        right--;
                    } else if (twoSum < needed) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 18: 4Sum...");
        p18 solver = new p18();

        // Test 1: [1,0,-1,0,-2,2], target = 0 -> [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
        List<List<Integer>> res1 = solver.fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0);
        assert res1.size() == 3 : "Expected 3 quadruplets, got " + res1.size();
        assert res1.equals(List.of(
            List.of(-2, -1, 1, 2),
            List.of(-2, 0, 0, 2),
            List.of(-1, 0, 0, 1)
        )) : "Test 1 mismatch: " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: [2,2,2,2,2], target = 8 -> [[2,2,2,2]]
        List<List<Integer>> res2 = solver.fourSum(new int[]{2, 2, 2, 2, 2}, 8);
        assert res2.equals(List.of(List.of(2, 2, 2, 2))) : "Test 2 mismatch: " + res2;
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: 32-bit integer overflow guard [1000000000,1000000000,1000000000,1000000000], target = -294967296 -> []
        List<List<Integer>> res3 = solver.fourSum(
            new int[]{1_000_000_000, 1_000_000_000, 1_000_000_000, 1_000_000_000},
            -294_967_296
        );
        assert res3.isEmpty() : "Expected [] on 32-bit overflow test, got " + res3;
        System.out.println("Test 3: 64-bit overflow protection -> [] (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
