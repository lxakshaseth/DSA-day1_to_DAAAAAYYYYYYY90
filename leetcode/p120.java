package leetcode;

import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 120: Triangle
 * https://leetcode.com/problems/triangle/
 *
 * Given a triangle array, return the minimum path sum from top to bottom.
 * For each step, you may move to index i or index i + 1 on the row below.
 */
public class p120 {

    /**
     * Bottom-Up Space-Optimized 1-D Dynamic Programming.
     *
     * Initializes a 1-D DP array with the bottom row and folds upward row by row
     * without mutating the input triangle structure.
     *
     * Time Complexity: O(n^2) where n is the number of rows
     * Space Complexity: O(n) auxiliary space
     */
    public int minimumTotal(List<List<Integer>> triangle) {
        if (triangle == null || triangle.isEmpty()) {
            return 0;
        }

        int n = triangle.size();
        int[] dp = new int[n];

        List<Integer> lastRow = triangle.get(n - 1);
        for (int col = 0; col < n; col++) {
            dp[col] = lastRow.get(col);
        }

        for (int row = n - 2; row >= 0; row--) {
            List<Integer> currRow = triangle.get(row);
            for (int col = 0; col <= row; col++) {
                dp[col] = Math.min(dp[col], dp[col + 1]) + currRow.get(col);
            }
        }

        return dp[0];
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 120: Triangle...");
        p120 solver = new p120();

        // Test 1: [[2],[3,4],[6,5,7],[4,1,8,3]] -> 11 (2 + 3 + 5 + 1)
        List<List<Integer>> tri1 = Arrays.asList(
            List.of(2),
            List.of(3, 4),
            List.of(6, 5, 7),
            List.of(4, 1, 8, 3)
        );
        int res1 = solver.minimumTotal(tri1);
        assert res1 == 11 : "Expected 11, got " + res1;
        System.out.println("Test 1: 4-row triangle -> " + res1 + " (Passed)");

        // Test 2: Single element [[-10]] -> -10
        List<List<Integer>> tri2 = List.of(List.of(-10));
        int res2 = solver.minimumTotal(tri2);
        assert res2 == -10 : "Expected -10, got " + res2;
        System.out.println("Test 2: [[-10]] -> " + res2 + " (Passed)");

        // Test 3: Negative values [[-1],[2,3],[1,-1,-3]] -> -1 (-1 + 3 + -3)
        List<List<Integer>> tri3 = Arrays.asList(
            List.of(-1),
            List.of(2, 3),
            List.of(1, -1, -3)
        );
        int res3 = solver.minimumTotal(tri3);
        assert res3 == -1 : "Expected -1, got " + res3;
        System.out.println("Test 3: Negative paths -> " + res3 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
