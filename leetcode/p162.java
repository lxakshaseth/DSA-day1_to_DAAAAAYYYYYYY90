package leetcode;

/**
 * LeetCode 162: Find Peak Element
 * https://leetcode.com/problems/find-peak-element/
 *
 * A peak element is an element that is strictly greater than its neighbors.
 * Given a 0-indexed integer array nums, find a peak element and return its index
 * in O(log n) time.
 */
public class p162 {

    /**
     * Binary Search on Local Gradient Slope.
     *
     * Since boundary Sentinels nums[-1] = nums[n] = -infinity and adjacent elements
     * are distinct, moving toward the higher neighbor guarantees encountering a peak.
     *
     * Time Complexity: O(log n)
     * Space Complexity: O(1) auxiliary space
     */
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < nums[mid + 1]) {
                // Rising slope: a peak exists strictly to the right
                left = mid + 1;
            } else {
                // Falling slope: mid itself or a left element is a peak
                right = mid;
            }
        }

        return left;
    }

    private static boolean isPeak(int[] nums, int idx) {
        boolean greaterThanLeft = (idx == 0) || nums[idx] > nums[idx - 1];
        boolean greaterThanRight = (idx == nums.length - 1) || nums[idx] > nums[idx + 1];
        return greaterThanLeft && greaterThanRight;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 162: Find Peak Element...");
        p162 solver = new p162();

        // Test 1: [1, 2, 3, 1] -> 2 (value 3)
        int[] nums1 = {1, 2, 3, 1};
        int res1 = solver.findPeakElement(nums1);
        assert res1 == 2 && isPeak(nums1, res1) : "Expected index 2, got " + res1;
        System.out.println("Test 1: [1,2,3,1] -> index " + res1 + " (Passed)");

        // Test 2: [1, 2, 1, 3, 5, 6, 4] -> peak index 1 or 5
        int[] nums2 = {1, 2, 1, 3, 5, 6, 4};
        int res2 = solver.findPeakElement(nums2);
        assert isPeak(nums2, res2) : "Index " + res2 + " is not a peak!";
        System.out.println("Test 2: [1,2,1,3,5,6,4] -> index " + res2 + " (Passed)");

        // Test 3: Strictly increasing [1, 2, 3, 4, 5] -> 4
        int[] nums3 = {1, 2, 3, 4, 5};
        int res3 = solver.findPeakElement(nums3);
        assert res3 == 4 : "Expected index 4, got " + res3;
        System.out.println("Test 3: Strictly increasing -> index " + res3 + " (Passed)");

        // Test 4: Strictly decreasing [5, 4, 3, 2, 1] -> 0
        int[] nums4 = {5, 4, 3, 2, 1};
        int res4 = solver.findPeakElement(nums4);
        assert res4 == 0 : "Expected index 0, got " + res4;
        System.out.println("Test 4: Strictly decreasing -> index " + res4 + " (Passed)");

        // Test 5: Single element [42] -> 0
        assert solver.findPeakElement(new int[]{42}) == 0 : "Expected index 0";
        System.out.println("Test 5: Single element -> index 0 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
