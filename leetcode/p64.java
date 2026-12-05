package leetcode;

/**
 * LeetCode 64: Minimum Path Sum
 * https://leetcode.com/problems/minimum-path-sum/
 *
 * Given an m x n grid filled with non-negative numbers, find a path from top left
 * to bottom right, which minimizes the sum of all numbers along its path.
 * Note: You can only move either down or right at any point in time.
 */
public class p64 {

    /**
     * Space-Optimized 1-D Dynamic Programming.
     *
     * Rolling array dp[c] tracks the minimum path sum to reach column c in the current row.
     * Transition: dp[c] = min(dp[c] (from above), dp[c - 1] (from left)) + grid[r][c].
     *
     * Time Complexity: O(m * n)
     * Space Complexity: O(n) auxiliary space
     */
    public int minPathSum(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int m = grid.length;
        int n = grid[0].length;
        int[] dp = new int[n];

        // Base case: initialize first row via prefix sums
        dp[0] = grid[0][0];
        for (int c = 1; c < n; c++) {
            dp[c] = dp[c - 1] + grid[0][c];
        }

        // Compute minimum path sums row by row
        for (int r = 1; r < m; r++) {
            dp[0] += grid[r][0];
            for (int c = 1; c < n; c++) {
                dp[c] = Math.min(dp[c], dp[c - 1]) + grid[r][c];
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 64: Minimum Path Sum...");
        p64 solver = new p64();

        // Test 1: [[1,3,1],[1,5,1],[4,2,1]] -> 7 (1 -> 3 -> 1 -> 1 -> 1)
        int[][] grid1 = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
        int res1 = solver.minPathSum(grid1);
        assert res1 == 7 : "Expected 7, got " + res1;
        System.out.println("Test 1: 3x3 grid -> " + res1 + " (Passed)");

        // Test 2: [[1,2,3],[4,5,6]] -> 12 (1 -> 2 -> 3 -> 6)
        int[][] grid2 = {{1, 2, 3}, {4, 5, 6}};
        int res2 = solver.minPathSum(grid2);
        assert res2 == 12 : "Expected 12, got " + res2;
        System.out.println("Test 2: 2x3 grid -> " + res2 + " (Passed)");

        // Test 3: Single row [[1, 2, 3, 4]] -> 10
        int[][] grid3 = {{1, 2, 3, 4}};
        assert solver.minPathSum(grid3) == 10 : "Expected 10";
        System.out.println("Test 3: Single row -> 10 (Passed)");

        // Test 4: Single column [[1],[2],[3]] -> 6
        int[][] grid4 = {{1}, {2}, {3}};
        assert solver.minPathSum(grid4) == 6 : "Expected 6";
        System.out.println("Test 4: Single column -> 6 (Passed)");

        // Test 5: 1x1 grid [[42]] -> 42
        int[][] grid5 = {{42}};
        assert solver.minPathSum(grid5) == 42 : "Expected 42";
        System.out.println("Test 5: 1x1 grid -> 42 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
