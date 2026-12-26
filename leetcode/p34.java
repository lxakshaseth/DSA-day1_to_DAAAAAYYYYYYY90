package leetcode;

import java.util.Arrays;

/**
 * LeetCode 34: Find First and Last Position of Element in Sorted Array
 * https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Given an array of integers nums sorted in non-decreasing order,
 * find the starting and ending position of a given target value in O(log n) time.
 */
public class p34 {

    /**
     * Dual Binary Search via Unified Boundary Helper.
     *
     * Runs binary search to find the leftmost occurrence; if present, runs a second
     * binary search to locate the rightmost occurrence.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1) auxiliary space
     */
    public int[] searchRange(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new int[]{-1, -1};
        }

        int first = findBound(nums, target, true);
        if (first == -1) {
            return new int[]{-1, -1};
        }

        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    private int findBound(int[] nums, int target, boolean findFirst) {
        int left = 0;
        int right = nums.length - 1;
        int bound = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                bound = mid;
                if (findFirst) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return bound;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 34: Find First and Last Position of Element...");
        p34 solver = new p34();

        // Test 1: [5,7,7,8,8,10], target = 8 -> [3, 4]
        int[] res1 = solver.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8);
        assert Arrays.equals(res1, new int[]{3, 4}) : "Test 1 failed";
        System.out.println("Test 1: [5,7,7,8,8,10], target=8 -> " + Arrays.toString(res1) + " (Passed)");

        // Test 2: [5,7,7,8,8,10], target = 6 -> [-1, -1]
        int[] res2 = solver.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6);
        assert Arrays.equals(res2, new int[]{-1, -1}) : "Test 2 failed";
        System.out.println("Test 2: target absent -> " + Arrays.toString(res2) + " (Passed)");

        // Test 3: Empty array -> [-1, -1]
        assert Arrays.equals(solver.searchRange(new int[]{}, 0), new int[]{-1, -1}) : "Test 3 failed";
        System.out.println("Test 3: Empty array -> [-1, -1] (Passed)");

        // Test 4: Single occurrence & all duplicates [2, 2, 2, 2], target = 2 -> [0, 3]
        assert Arrays.equals(solver.searchRange(new int[]{1}, 1), new int[]{0, 0}) : "Test 4a failed";
        assert Arrays.equals(solver.searchRange(new int[]{2, 2, 2, 2}, 2), new int[]{0, 3}) : "Test 4b failed";
        System.out.println("Test 4: Single & all-duplicate cases (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
