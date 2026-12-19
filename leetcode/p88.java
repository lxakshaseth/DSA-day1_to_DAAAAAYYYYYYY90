package leetcode;

import java.util.Arrays;

/**
 * LeetCode 88: Merge Sorted Array
 * https://leetcode.com/problems/merge-sorted-array/
 *
 * You are given two integer arrays nums1 and nums2, sorted in non-decreasing order,
 * and two integers m and n, representing the number of elements in nums1 and nums2.
 * Merge nums2 into nums1 in-place in sorted order.
 */
public class p88 {

    /**
     * Reverse Three-Pointer In-Place Merge.
     *
     * Fills nums1 backward from index (m + n - 1) so unmerged elements in nums1
     * are never overwritten. Terminates early once all elements of nums2 are placed.
     *
     * Time Complexity: O(m + n) single backward pass
     * Space Complexity: O(1) auxiliary space
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int writeIdx = m + n - 1;

        while (p2 >= 0) {
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[writeIdx--] = nums1[p1--];
            } else {
                nums1[writeIdx--] = nums2[p2--];
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 88: Merge Sorted Array...");
        p88 solver = new p88();

        // Test 1: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3 -> [1,2,2,3,5,6]
        int[] nums1_1 = {1, 2, 3, 0, 0, 0};
        solver.merge(nums1_1, 3, new int[]{2, 5, 6}, 3);
        assert Arrays.equals(nums1_1, new int[]{1, 2, 2, 3, 5, 6}) : "Test 1 failed";
        System.out.println("Test 1: " + Arrays.toString(nums1_1) + " (Passed)");

        // Test 2: nums1 = [1], m = 1, nums2 = [], n = 0 -> [1]
        int[] nums1_2 = {1};
        solver.merge(nums1_2, 1, new int[]{}, 0);
        assert Arrays.equals(nums1_2, new int[]{1}) : "Test 2 failed";
        System.out.println("Test 2: " + Arrays.toString(nums1_2) + " (Passed)");

        // Test 3: nums1 = [0], m = 0, nums2 = [1], n = 1 -> [1]
        int[] nums1_3 = {0};
        solver.merge(nums1_3, 0, new int[]{1}, 1);
        assert Arrays.equals(nums1_3, new int[]{1}) : "Test 3 failed";
        System.out.println("Test 3: " + Arrays.toString(nums1_3) + " (Passed)");

        // Test 4: All of nums2 strictly smaller than nums1
        int[] nums1_4 = {4, 5, 6, 0, 0, 0};
        solver.merge(nums1_4, 3, new int[]{1, 2, 3}, 3);
        assert Arrays.equals(nums1_4, new int[]{1, 2, 3, 4, 5, 6}) : "Test 4 failed";
        System.out.println("Test 4: nums2 < nums1 -> " + Arrays.toString(nums1_4) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
