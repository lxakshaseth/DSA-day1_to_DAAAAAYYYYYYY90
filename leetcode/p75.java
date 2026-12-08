package leetcode;

import java.util.Arrays;

/**
 * LeetCode 75: Sort Colors
 * https://leetcode.com/problems/sort-colors/
 *
 * Given an array nums with n objects colored red, white, or blue (represented by 0, 1, and 2),
 * sort them in-place so that objects of the same color are adjacent in the order 0, 1, 2.
 */
public class p75 {

    /**
     * Dutch National Flag Three-Way Partition (Single Pass, In-Place).
     *
     * Invariants:
     * - [0 .. low - 1]: all 0s
     * - [low .. mid - 1]: all 1s
     * - [mid .. high]: unexplored
     * - [high + 1 .. n - 1]: all 2s
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public void sortColors(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low++, mid++);
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high--);
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 75: Sort Colors...");
        p75 solver = new p75();

        // Test 1: [2, 0, 2, 1, 1, 0] -> [0, 0, 1, 1, 2, 2]
        int[] nums1 = {2, 0, 2, 1, 1, 0};
        solver.sortColors(nums1);
        assert Arrays.equals(nums1, new int[]{0, 0, 1, 1, 2, 2}) : "Test 1 failed";
        System.out.println("Test 1: " + Arrays.toString(nums1) + " (Passed)");

        // Test 2: [2, 0, 1] -> [0, 1, 2]
        int[] nums2 = {2, 0, 1};
        solver.sortColors(nums2);
        assert Arrays.equals(nums2, new int[]{0, 1, 2}) : "Test 2 failed";
        System.out.println("Test 2: " + Arrays.toString(nums2) + " (Passed)");

        // Test 3: Single element [0], [1], [2] and already sorted
        int[] nums3 = {0, 0, 1, 2, 2};
        solver.sortColors(nums3);
        assert Arrays.equals(nums3, new int[]{0, 0, 1, 2, 2}) : "Test 3 failed";
        System.out.println("Test 3: Already sorted -> " + Arrays.toString(nums3) + " (Passed)");

        // Test 4: Reverse sorted [2, 2, 1, 1, 0, 0] -> [0, 0, 1, 1, 2, 2]
        int[] nums4 = {2, 2, 1, 1, 0, 0};
        solver.sortColors(nums4);
        assert Arrays.equals(nums4, new int[]{0, 0, 1, 1, 2, 2}) : "Test 4 failed";
        System.out.println("Test 4: Reverse sorted -> " + Arrays.toString(nums4) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
