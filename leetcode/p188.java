package leetcode;

import java.util.Arrays;

/**
 * LeetCode 188: Best Time to Buy and Sell Stock IV
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 *
 * You are given an integer array prices and an integer k.
 * Find the maximum profit you can achieve completing at most k transactions.
 */
public class p188 {

    /**
     * K-Transaction State DP with Unlimited-Transaction Greedy Bypass.
     *
     * When k >= prices.length / 2, at most floor(n / 2) transactions can occur anyway,
     * so greedily accumulating all positive day-over-day slopes solves it in O(n) / O(1).
     * Otherwise tracks buy[t] and sell[t] states for t in [1..k].
     *
     * Time Complexity: O(n * min(k, n))
     * Space Complexity: O(min(k, n))
     */
    public int maxProfit(int k, int[] prices) {
        if (k <= 0 || prices == null || prices.length <= 1) {
            return 0;
        }

        int n = prices.length;
        if (k >= n / 2) {
            return maxProfitUnlimited(prices);
        }

        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);

        for (int price : prices) {
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - price);
                sell[t] = Math.max(sell[t], buy[t] + price);
            }
        }

        return sell[k];
    }

    private int maxProfitUnlimited(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 188: Best Time to Buy and Sell Stock IV...");
        p188 solver = new p188();

        // Test 1: k = 2, prices = [2, 4, 1] -> 2
        int res1 = solver.maxProfit(2, new int[]{2, 4, 1});
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: k=2, [2,4,1] -> " + res1 + " (Passed)");

        // Test 2: k = 2, prices = [3, 2, 6, 5, 0, 3] -> 7 ((6-2) + (3-0))
        int res2 = solver.maxProfit(2, new int[]{3, 2, 6, 5, 0, 3});
        assert res2 == 7 : "Expected 7, got " + res2;
        System.out.println("Test 2: k=2, [3,2,6,5,0,3] -> " + res2 + " (Passed)");

        // Test 3: Large k bypass (k = 100, prices = [1, 5, 2, 8]) -> 10
        int res3 = solver.maxProfit(100, new int[]{1, 5, 2, 8});
        assert res3 == 10 : "Expected 10, got " + res3;
        System.out.println("Test 3: Greedy bypass (k >= n/2) -> " + res3 + " (Passed)");

        // Test 4: k = 0 -> 0
        assert solver.maxProfit(0, new int[]{1, 2, 3}) == 0 : "Expected 0 for k=0";
        System.out.println("Test 4: k=0 -> 0 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
