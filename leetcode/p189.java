package leetcode;

import java.util.Arrays;

/**
 * LeetCode 189: Rotate Array
 * https://leetcode.com/problems/rotate-array/
 *
 * Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
 * Solved in-place with O(1) extra space.
 */
public class p189 {

    /**
     * Three-Step In-Place Array Reversal.
     *
     * 1. Reverse the entire array [0 .. n - 1].
     * 2. Reverse the first k elements [0 .. k - 1].
     * 3. Reverse the remaining elements [k .. n - 1].
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) auxiliary space
     */
    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int n = nums.length;
        k %= n;
        if (k == 0) {
            return;
        }

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 189: Rotate Array...");
        p189 solver = new p189();

        // Test 1: [1,2,3,4,5,6,7], k = 3 -> [5,6,7,1,2,3,4]
        int[] nums1 = {1, 2, 3, 4, 5, 6, 7};
        solver.rotate(nums1, 3);
        assert Arrays.equals(nums1, new int[]{5, 6, 7, 1, 2, 3, 4}) : "Test 1 failed";
        System.out.println("Test 1: k = 3 -> " + Arrays.toString(nums1) + " (Passed)");

        // Test 2: [-1,-100,3,99], k = 2 -> [3,99,-1,-100]
        int[] nums2 = {-1, -100, 3, 99};
        solver.rotate(nums2, 2);
        assert Arrays.equals(nums2, new int[]{3, 99, -1, -100}) : "Test 2 failed";
        System.out.println("Test 2: k = 2 -> " + Arrays.toString(nums2) + " (Passed)");

        // Test 3: k larger than array length ([1,2,3], k = 4 -> [3,1,2])
        int[] nums3 = {1, 2, 3};
        solver.rotate(nums3, 4);
        assert Arrays.equals(nums3, new int[]{3, 1, 2}) : "Test 3 failed";
        System.out.println("Test 3: k > n -> " + Arrays.toString(nums3) + " (Passed)");

        // Test 4: k = 0 and k = n (no-op)
        int[] nums4 = {10, 20, 30};
        solver.rotate(nums4, 0);
        assert Arrays.equals(nums4, new int[]{10, 20, 30}) : "Test 4a failed";
        solver.rotate(nums4, 3);
        assert Arrays.equals(nums4, new int[]{10, 20, 30}) : "Test 4b failed";
        System.out.println("Test 4: Full-cycle / zero rotations (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
