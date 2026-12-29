package leetcode;

/**
 * LeetCode 123: Best Time to Buy and Sell Stock III
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/
 *
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * Find the maximum profit you can achieve. You may complete at most two transactions.
 */
public class p123 {

    /**
     * Single-Pass O(1) Space Four-State Dynamic Programming.
     *
     * Tracks the best cash balance across four sequential transaction phases:
     * buy1 -> sell1 -> buy2 -> sell2.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length <= 1) {
            return 0;
        }

        int buy1 = Integer.MIN_VALUE;
        int sell1 = 0;
        int buy2 = Integer.MIN_VALUE;
        int sell2 = 0;

        for (int price : prices) {
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }

        return sell2;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 123: Best Time to Buy and Sell Stock III...");
        p123 solver = new p123();

        // Test 1: [3,3,5,0,0,3,1,4] -> 6 ((3-0) + (4-1))
        int res1 = solver.maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4});
        assert res1 == 6 : "Expected 6, got " + res1;
        System.out.println("Test 1: [3,3,5,0,0,3,1,4] -> " + res1 + " (Passed)");

        // Test 2: [1,2,3,4,5] -> 4 (single transaction optimal)
        int res2 = solver.maxProfit(new int[]{1, 2, 3, 4, 5});
        assert res2 == 4 : "Expected 4, got " + res2;
        System.out.println("Test 2: Monotonic increasing -> " + res2 + " (Passed)");

        // Test 3: [7,6,4,3,1] -> 0 (no profitable transaction)
        int res3 = solver.maxProfit(new int[]{7, 6, 4, 3, 1});
        assert res3 == 0 : "Expected 0, got " + res3;
        System.out.println("Test 3: Monotonic decreasing -> " + res3 + " (Passed)");

        // Test 4: Three peaks [1,2,4,2,5,7,2,4,9,0] -> 13 (1->7 is 6, 2->9 is 7 -> 13)
        int res4 = solver.maxProfit(new int[]{1, 2, 4, 2, 5, 7, 2, 4, 9, 0});
        assert res4 == 13 : "Expected 13, got " + res4;
        System.out.println("Test 4: Multi-peak cap at 2 transactions -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
