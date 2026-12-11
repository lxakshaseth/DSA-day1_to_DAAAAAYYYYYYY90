package leetcode;

import java.util.Arrays;

/**
 * LeetCode 31: Next Permutation
 * https://leetcode.com/problems/next-permutation/
 *
 * Rearrange numbers into the lexicographically next greater permutation of numbers.
 * If such an arrangement is impossible, rearrange as the lowest possible order (ascending).
 * Must be done in-place using only constant extra memory.
 */
public class p31 {

    /**
     * Single-Pass Pivot Search + Rightmost Successor Swap + Suffix Reversal.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) auxiliary space
     */
    public void nextPermutation(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int n = nums.length;
        int pivot = n - 2;

        // 1. Find the rightmost ascending step (nums[pivot] < nums[pivot + 1])
        while (pivot >= 0 && nums[pivot] >= nums[pivot + 1]) {
            pivot--;
        }

        // 2. If a pivot exists, swap it with the smallest larger element to its right
        if (pivot >= 0) {
            int successor = n - 1;
            while (nums[successor] <= nums[pivot]) {
                successor--;
            }
            swap(nums, pivot, successor);
        }

        // 3. Reverse the suffix after pivot (turns descending suffix into ascending)
        reverse(nums, pivot + 1, n - 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left++, right--);
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 31: Next Permutation...");
        p31 solver = new p31();

        // Test 1: [1, 2, 3] -> [1, 3, 2]
        int[] nums1 = {1, 2, 3};
        solver.nextPermutation(nums1);
        assert Arrays.equals(nums1, new int[]{1, 3, 2}) : "Test 1 failed";
        System.out.println("Test 1: [1, 2, 3] -> " + Arrays.toString(nums1) + " (Passed)");

        // Test 2: [3, 2, 1] -> [1, 2, 3] (wrap around to smallest)
        int[] nums2 = {3, 2, 1};
        solver.nextPermutation(nums2);
        assert Arrays.equals(nums2, new int[]{1, 2, 3}) : "Test 2 failed";
        System.out.println("Test 2: [3, 2, 1] -> " + Arrays.toString(nums2) + " (Passed)");

        // Test 3: [1, 1, 5] -> [1, 5, 1] (duplicate handling)
        int[] nums3 = {1, 1, 5};
        solver.nextPermutation(nums3);
        assert Arrays.equals(nums3, new int[]{1, 5, 1}) : "Test 3 failed";
        System.out.println("Test 3: [1, 1, 5] -> " + Arrays.toString(nums3) + " (Passed)");

        // Test 4: [1, 3, 5, 4, 2] -> [1, 4, 2, 3, 5]
        int[] nums4 = {1, 3, 5, 4, 2};
        solver.nextPermutation(nums4);
        assert Arrays.equals(nums4, new int[]{1, 4, 2, 3, 5}) : "Test 4 failed";
        System.out.println("Test 4: [1, 3, 5, 4, 2] -> " + Arrays.toString(nums4) + " (Passed)");

        // Test 5: Duplicate pivot/successor [1, 5, 1] -> [5, 1, 1]
        int[] nums5 = {1, 5, 1};
        solver.nextPermutation(nums5);
        assert Arrays.equals(nums5, new int[]{5, 1, 1}) : "Test 5 failed";
        System.out.println("Test 5: [1, 5, 1] -> " + Arrays.toString(nums5) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
