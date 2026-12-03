package leetcode;

/**
 * LeetCode 746: Min Cost Climbing Stairs
 * https://leetcode.com/problems/min-cost-climbing-stairs/
 *
 * You are given an integer array cost where cost[i] is the cost of ith step on a staircase.
 * Once you pay the cost, you can either climb one or two steps.
 * You can either start from the step with index 0, or the step with index 1.
 * Return the minimum cost to reach the top of the floor.
 */
public class p746 {

    /**
     * Space-Optimized 1-D Dynamic Programming (Rolling Variables).
     *
     * Let dp[i] be the minimum cost to reach step i (just before paying cost[i]).
     * Base cases: dp[0] = 0, dp[1] = 0 (can start from index 0 or 1 for free).
     * Transition: dp[i] = min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]).
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int minCostClimbingStairs(int[] cost) {
        if (cost == null || cost.length <= 1) {
            return 0;
        }

        int prev2 = 0; // dp[i - 2]
        int prev1 = 0; // dp[i - 1]

        for (int i = 2; i <= cost.length; i++) {
            int curr = Math.min(prev1 + cost[i - 1], prev2 + cost[i - 2]);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 746: Min Cost Climbing Stairs...");
        p746 solver = new p746();

        // Test 1: [10, 15, 20] -> 15 (start at index 1, pay 15, jump 2 steps to top)
        int res1 = solver.minCostClimbingStairs(new int[]{10, 15, 20});
        assert res1 == 15 : "Expected 15, got " + res1;
        System.out.println("Test 1: [10, 15, 20] -> " + res1 + " (Passed)");

        // Test 2: [1, 100, 1, 1, 1, 100, 1, 1, 100, 1] -> 6
        int res2 = solver.minCostClimbingStairs(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1});
        assert res2 == 6 : "Expected 6, got " + res2;
        System.out.println("Test 2: [1, 100, ...] -> " + res2 + " (Passed)");

        // Test 3: Two elements [5, 10] -> 5
        int res3 = solver.minCostClimbingStairs(new int[]{5, 10});
        assert res3 == 5 : "Expected 5, got " + res3;
        System.out.println("Test 3: [5, 10] -> " + res3 + " (Passed)");

        // Test 4: All zeroes [0, 0, 0, 0] -> 0
        int res4 = solver.minCostClimbingStairs(new int[]{0, 0, 0, 0});
        assert res4 == 0 : "Expected 0, got " + res4;
        System.out.println("Test 4: [0, 0, 0, 0] -> " + res4 + " (Passed)");

        // Test 5: Equal costs [10, 10, 10, 10] -> 20
        int res5 = solver.minCostClimbingStairs(new int[]{10, 10, 10, 10});
        assert res5 == 20 : "Expected 20, got " + res5;
        System.out.println("Test 5: [10, 10, 10, 10] -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
