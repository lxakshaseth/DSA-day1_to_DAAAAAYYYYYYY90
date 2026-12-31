package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 228: Summary Ranges
 * https://leetcode.com/problems/summary-ranges/
 *
 * You are given a sorted unique integer array nums. Return the smallest sorted
 * list of ranges that cover all the numbers in the array exactly.
 */
public class p228 {

    /**
     * Single-Pass Contiguous Range Grouping.
     *
     * Advances a forward pointer across consecutive integers (`nums[i] + 1 == nums[i + 1]`)
     * and formats either `"start"` (single element) or `"start->end"`.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space (excluding returned list)
     */
    public List<String> summaryRanges(int[] nums) {
        List<String> ranges = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return ranges;
        }

        int n = nums.length;
        int i = 0;

        while (i < n) {
            int start = nums[i];
            while (i + 1 < n && nums[i] + 1 == nums[i + 1]) {
                i++;
            }

            if (start == nums[i]) {
                ranges.add(String.valueOf(start));
            } else {
                ranges.add(start + "->" + nums[i]);
            }
            i++;
        }

        return ranges;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 228: Summary Ranges...");
        p228 solver = new p228();

        // Test 1: [0,1,2,4,5,7] -> ["0->2","4->5","7"]
        List<String> res1 = solver.summaryRanges(new int[]{0, 1, 2, 4, 5, 7});
        assert res1.equals(List.of("0->2", "4->5", "7")) : "Test 1 failed: " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: [0,2,3,4,6,8,9] -> ["0","2->4","6","8->9"]
        List<String> res2 = solver.summaryRanges(new int[]{0, 2, 3, 4, 6, 8, 9});
        assert res2.equals(List.of("0", "2->4", "6", "8->9")) : "Test 2 failed: " + res2;
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: Extreme integer bounds & negatives
        List<String> res3 = solver.summaryRanges(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE + 1, Integer.MAX_VALUE});
        assert res3.equals(List.of("-2147483648->-2147483647", "2147483647")) : "Test 3 failed: " + res3;
        System.out.println("Test 3: Extreme 32-bit bounds -> " + res3 + " (Passed)");

        // Test 4: Empty and single element
        assert solver.summaryRanges(new int[]{}).isEmpty() : "Expected empty list";
        assert solver.summaryRanges(new int[]{5}).equals(List.of("5")) : "Expected ['5']";
        System.out.println("Test 4: Empty & single element (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
