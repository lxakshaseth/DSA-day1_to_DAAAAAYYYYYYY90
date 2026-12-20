package leetcode;

/**
 * LeetCode 63: Unique Paths II
 * https://leetcode.com/problems/unique-paths-ii/
 *
 * You are given an m x n integer array obstacleGrid where obstacles are marked as 1
 * and open spaces as 0. A robot moves from top-left to bottom-right moving only
 * down or right. Return the number of unique paths avoiding obstacles.
 */
public class p63 {

    /**
     * Space-Optimized 1-D Dynamic Programming.
     *
     * Rolling array dp[c] stores the number of valid paths reaching column c
     * in the current row. An obstacle cell resets dp[c] = 0; otherwise
     * dp[c] accumulates paths from above (existing dp[c]) and left (dp[c - 1]).
     *
     * Time Complexity: O(m * n)
     * Space Complexity: O(n) auxiliary space
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid == null || obstacleGrid.length == 0 || obstacleGrid[0].length == 0) {
            return 0;
        }
        if (obstacleGrid[0][0] == 1) {
            return 0;
        }

        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;

        for (int[] row : obstacleGrid) {
            for (int c = 0; c < n; c++) {
                if (row[c] == 1) {
                    dp[c] = 0;
                } else if (c > 0) {
                    dp[c] += dp[c - 1];
                }
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 63: Unique Paths II...");
        p63 solver = new p63();

        // Test 1: [[0,0,0],[0,1,0],[0,0,0]] -> 2
        int[][] grid1 = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int res1 = solver.uniquePathsWithObstacles(grid1);
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: 3x3 with center obstacle -> " + res1 + " (Passed)");

        // Test 2: [[0,1],[0,0]] -> 1
        int[][] grid2 = {{0, 1}, {0, 0}};
        int res2 = solver.uniquePathsWithObstacles(grid2);
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: 2x2 grid -> " + res2 + " (Passed)");

        // Test 3: Start blocked [[1, 0]] -> 0 and End blocked [[0, 1]] -> 0
        assert solver.uniquePathsWithObstacles(new int[][]{{1, 0}}) == 0 : "Expected 0 when start blocked";
        assert solver.uniquePathsWithObstacles(new int[][]{{0, 1}}) == 0 : "Expected 0 when end blocked";
        System.out.println("Test 3: Start/end blocked -> 0 (Passed)");

        // Test 4: Completely blocked first column [[0,0],[1,0],[0,0]] -> 1
        int[][] grid4 = {{0, 0}, {1, 0}, {0, 0}};
        int res4 = solver.uniquePathsWithObstacles(grid4);
        assert res4 == 1 : "Expected 1, got " + res4;
        System.out.println("Test 4: First column blocked -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
