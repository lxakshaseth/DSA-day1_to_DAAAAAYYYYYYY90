package leetcode;

/**
 * LeetCode 41: First Missing Positive
 * https://leetcode.com/problems/first-missing-positive/
 *
 * Given an unsorted integer array nums, return the smallest positive integer
 * that is not present in nums.
 * Must run in O(n) time and use O(1) auxiliary space.
 */
public class p41 {

    /**
     * In-Place Cyclic Sort (Index Placement).
     *
     * Places each positive integer x in [1, n] at index x - 1 via swaps.
     * The first index i where nums[i] != i + 1 reveals the missing positive i + 1.
     *
     * Time Complexity: O(n) - Each swap places at least one element into its final position.
     * Space Complexity: O(1) auxiliary space.
     */
    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 1;
        }

        int n = nums.length;

        // Place each value x in [1, n] into its target index (x - 1)
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int targetIdx = nums[i] - 1;
                int temp = nums[targetIdx];
                nums[targetIdx] = nums[i];
                nums[i] = temp;
            }
        }

        // First index mismatch identifies the smallest missing positive integer
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 41: First Missing Positive...");
        p41 solver = new p41();

        // Test 1: [1, 2, 0] -> 3
        int res1 = solver.firstMissingPositive(new int[]{1, 2, 0});
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: [1, 2, 0] -> " + res1 + " (Passed)");

        // Test 2: [3, 4, -1, 1] -> 2
        int res2 = solver.firstMissingPositive(new int[]{3, 4, -1, 1});
        assert res2 == 2 : "Expected 2, got " + res2;
        System.out.println("Test 2: [3, 4, -1, 1] -> " + res2 + " (Passed)");

        // Test 3: [7, 8, 9, 11, 12] -> 1
        int res3 = solver.firstMissingPositive(new int[]{7, 8, 9, 11, 12});
        assert res3 == 1 : "Expected 1, got " + res3;
        System.out.println("Test 3: [7, 8, 9, 11, 12] -> " + res3 + " (Passed)");

        // Test 4: Duplicate values [1, 1] -> 2
        int res4 = solver.firstMissingPositive(new int[]{1, 1});
        assert res4 == 2 : "Expected 2, got " + res4;
        System.out.println("Test 4: [1, 1] -> " + res4 + " (Passed)");

        // Test 5: Complete 1..n permutation [3, 1, 2] -> 4
        int res5 = solver.firstMissingPositive(new int[]{3, 1, 2});
        assert res5 == 4 : "Expected 4, got " + res5;
        System.out.println("Test 5: [3, 1, 2] -> " + res5 + " (Passed)");

        // Test 6: Single element [1] -> 2 and [2] -> 1
        assert solver.firstMissingPositive(new int[]{1}) == 2 : "Expected 2";
        assert solver.firstMissingPositive(new int[]{2}) == 1 : "Expected 1";
        System.out.println("Test 6: Single elements (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
