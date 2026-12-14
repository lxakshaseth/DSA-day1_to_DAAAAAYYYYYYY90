package leetcode;

import java.util.Arrays;

/**
 * LeetCode 179: Largest Number
 * https://leetcode.com/problems/largest-number/
 *
 * Given a list of non-negative integers nums, arrange them such that they form
 * the largest number and return it as a string.
 */
public class p179 {

    /**
     * Custom String Concatenation Comparator Sorting.
     *
     * Defines a total ordering on strings a and b by comparing (b + a) vs (a + b).
     * Handles the all-zeros edge case (e.g. [0, 0] -> "0").
     *
     * Time Complexity: O(n log n * k) where k is average digit length
     * Space Complexity: O(n * k) for string representations
     */
    public String largestNumber(int[] nums) {
        if (nums == null || nums.length == 0) {
            return "";
        }

        int n = nums.length;
        String[] strs = new String[n];
        for (int i = 0; i < n; i++) {
            strs[i] = String.valueOf(nums[i]);
        }

        // Sort descending by concatenated ordering (b + a) vs (a + b)
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));

        // If the largest element is "0", all elements are zeros
        if (strs[0].equals("0")) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 179: Largest Number...");
        p179 solver = new p179();

        // Test 1: [10, 2] -> "210"
        String res1 = solver.largestNumber(new int[]{10, 2});
        assert res1.equals("210") : "Expected '210', got " + res1;
        System.out.println("Test 1: [10, 2] -> " + res1 + " (Passed)");

        // Test 2: [3, 30, 34, 5, 9] -> "9534330"
        String res2 = solver.largestNumber(new int[]{3, 30, 34, 5, 9});
        assert res2.equals("9534330") : "Expected '9534330', got " + res2;
        System.out.println("Test 2: [3, 30, 34, 5, 9] -> " + res2 + " (Passed)");

        // Test 3: All zeroes [0, 0] -> "0"
        String res3 = solver.largestNumber(new int[]{0, 0});
        assert res3.equals("0") : "Expected '0', got " + res3;
        System.out.println("Test 3: [0, 0] -> " + res3 + " (Passed)");

        // Test 4: Mixed prefix overlap [34323, 3432] -> "343234323"
        String res4 = solver.largestNumber(new int[]{34323, 3432});
        assert res4.equals("343234323") : "Expected '343234323', got " + res4;
        System.out.println("Test 4: [34323, 3432] -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
