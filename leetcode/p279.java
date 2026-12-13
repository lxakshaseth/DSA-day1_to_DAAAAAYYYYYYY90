package leetcode;

import java.util.Arrays;

/**
 * LeetCode 279: Perfect Squares
 * https://leetcode.com/problems/perfect-squares/
 *
 * Given an integer n, return the least number of perfect square numbers that sum to n.
 */
public class p279 {

    /**
     * Bottom-Up 1-D Dynamic Programming (Unbounded Knapsack Pattern).
     *
     * Let dp[i] denote the minimum number of perfect squares summing to i.
     * Transition: dp[i] = min(dp[i], dp[i - j * j] + 1) for all 1 <= j^2 <= i.
     *
     * Time Complexity: O(n * sqrt(n))
     * Space Complexity: O(n)
     */
    public int numSquares(int n) {
        if (n <= 0) {
            return 0;
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, n);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 279: Perfect Squares...");
        p279 solver = new p279();

        // Test 1: n = 12 -> 3 (4 + 4 + 4)
        int res1 = solver.numSquares(12);
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: n = 12 -> " + res1 + " (Passed)");

        // Test 2: n = 13 -> 2 (4 + 9)
        int res2 = solver.numSquares(13);
        assert res2 == 2 : "Expected 2, got " + res2;
        System.out.println("Test 2: n = 13 -> " + res2 + " (Passed)");

        // Test 3: Exact square n = 16 -> 1
        int res3 = solver.numSquares(16);
        assert res3 == 1 : "Expected 1, got " + res3;
        System.out.println("Test 3: n = 16 -> " + res3 + " (Passed)");

        // Test 4: n = 1 -> 1
        assert solver.numSquares(1) == 1 : "Expected 1";
        System.out.println("Test 4: n = 1 -> 1 (Passed)");

        // Test 5: Requires 4 squares (e.g. n = 7 -> 4 + 1 + 1 + 1 = 4)
        int res5 = solver.numSquares(7);
        assert res5 == 4 : "Expected 4, got " + res5;
        System.out.println("Test 5: n = 7 -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
