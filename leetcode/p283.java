package leetcode;

import java.util.Arrays;

/**
 * LeetCode 283: Move Zeroes
 * https://leetcode.com/problems/move-zeroes/
 *
 * Given an integer array nums, move all 0's to the end of it while maintaining
 * the relative order of the non-zero elements. Must be done in-place.
 */
public class p283 {

    /**
     * In-Place Two-Pointer Compaction (Minimal Swaps).
     *
     * All elements before writeIdx are non-zero in their original relative order;
     * all elements in [writeIdx .. readIdx - 1] are zeros.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public void moveZeroes(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int writeIdx = 0;
        for (int readIdx = 0; readIdx < nums.length; readIdx++) {
            if (nums[readIdx] != 0) {
                if (writeIdx != readIdx) {
                    int temp = nums[writeIdx];
                    nums[writeIdx] = nums[readIdx];
                    nums[readIdx] = temp;
                }
                writeIdx++;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 283: Move Zeroes...");
        p283 solver = new p283();

        // Test 1: [0, 1, 0, 3, 12] -> [1, 3, 12, 0, 0]
        int[] nums1 = {0, 1, 0, 3, 12};
        solver.moveZeroes(nums1);
        assert Arrays.equals(nums1, new int[]{1, 3, 12, 0, 0}) : "Test 1 failed";
        System.out.println("Test 1: " + Arrays.toString(nums1) + " (Passed)");

        // Test 2: [0] -> [0]
        int[] nums2 = {0};
        solver.moveZeroes(nums2);
        assert Arrays.equals(nums2, new int[]{0}) : "Test 2 failed";
        System.out.println("Test 2: " + Arrays.toString(nums2) + " (Passed)");

        // Test 3: No zeroes [1, 2, 3] -> [1, 2, 3]
        int[] nums3 = {1, 2, 3};
        solver.moveZeroes(nums3);
        assert Arrays.equals(nums3, new int[]{1, 2, 3}) : "Test 3 failed";
        System.out.println("Test 3: No zeroes -> " + Arrays.toString(nums3) + " (Passed)");

        // Test 4: Leading zeroes and negatives [0, 0, -5, 0, 4] -> [-5, 4, 0, 0, 0]
        int[] nums4 = {0, 0, -5, 0, 4};
        solver.moveZeroes(nums4);
        assert Arrays.equals(nums4, new int[]{-5, 4, 0, 0, 0}) : "Test 4 failed";
        System.out.println("Test 4: Leading zeroes -> " + Arrays.toString(nums4) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
