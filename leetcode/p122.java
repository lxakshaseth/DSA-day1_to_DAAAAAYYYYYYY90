package leetcode;

/**
 * LeetCode 122: Best Time to Buy and Sell Stock II
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
 *
 * You are given an integer array prices where prices[i] is the price of a stock on day i.
 * You may complete as many transactions as you like (holding at most one share at a time).
 * Return the maximum profit achievable.
 */
public class p122 {

    /**
     * Single-Pass Greedy Positive Slope Accumulation.
     *
     * Every rising segment from valley to peak decomposes into the sum of
     * adjacent positive day-over-day price deltas.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }

        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }

        return profit;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 122: Best Time to Buy and Sell Stock II...");
        p122 solver = new p122();

        // Test 1: [7, 1, 5, 3, 6, 4] -> 7 ((5 - 1) + (6 - 3))
        int res1 = solver.maxProfit(new int[]{7, 1, 5, 3, 6, 4});
        assert res1 == 7 : "Expected 7, got " + res1;
        System.out.println("Test 1: [7,1,5,3,6,4] -> " + res1 + " (Passed)");

        // Test 2: Strictly increasing [1, 2, 3, 4, 5] -> 4
        int res2 = solver.maxProfit(new int[]{1, 2, 3, 4, 5});
        assert res2 == 4 : "Expected 4, got " + res2;
        System.out.println("Test 2: [1,2,3,4,5] -> " + res2 + " (Passed)");

        // Test 3: Strictly decreasing [7, 6, 4, 3, 1] -> 0
        int res3 = solver.maxProfit(new int[]{7, 6, 4, 3, 1});
        assert res3 == 0 : "Expected 0, got " + res3;
        System.out.println("Test 3: [7,6,4,3,1] -> " + res3 + " (Passed)");

        // Test 4: Single day [5] -> 0
        assert solver.maxProfit(new int[]{5}) == 0 : "Expected 0";
        System.out.println("Test 4: Single day -> 0 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
