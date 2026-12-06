package leetcode;

/**
 * LeetCode 221: Maximal Square
 * https://leetcode.com/problems/maximal-square/
 *
 * Given an m x n binary matrix filled with 0's and 1's,
 * find the largest square containing only 1's and return its area.
 */
public class p221 {

    /**
     * Space-Optimized 1-D Dynamic Programming.
     *
     * Let dp[c + 1] represent the maximum side length of an all-'1' square
     * whose bottom-right corner is at the current row and column c.
     * Uses prevDiag to retain the top-left diagonal value dp[r - 1][c - 1].
     *
     * Time Complexity: O(m * n)
     * Space Complexity: O(n) auxiliary space
     */
    public int maximalSquare(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int m = matrix.length;
        int n = matrix[0].length;
        int[] dp = new int[n + 1];
        int maxSide = 0;

        for (int r = 0; r < m; r++) {
            int prevDiag = 0;
            for (int c = 0; c < n; c++) {
                int temp = dp[c + 1]; // value from row r - 1, column c
                if (matrix[r][c] == '1') {
                    dp[c + 1] = Math.min(Math.min(dp[c], dp[c + 1]), prevDiag) + 1;
                    if (dp[c + 1] > maxSide) {
                        maxSide = dp[c + 1];
                    }
                } else {
                    dp[c + 1] = 0;
                }
                prevDiag = temp;
            }
        }

        return maxSide * maxSide;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 221: Maximal Square...");
        p221 solver = new p221();

        // Test 1: Standard 4x5 matrix -> area 4 (2x2 square)
        char[][] mat1 = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };
        int res1 = solver.maximalSquare(mat1);
        assert res1 == 4 : "Expected 4, got " + res1;
        System.out.println("Test 1: 4x5 matrix -> " + res1 + " (Passed)");

        // Test 2: 2x2 matrix -> area 1
        char[][] mat2 = {
            {'0', '1'},
            {'1', '0'}
        };
        int res2 = solver.maximalSquare(mat2);
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: 2x2 matrix -> " + res2 + " (Passed)");

        // Test 3: All zeroes [['0']] -> 0
        char[][] mat3 = {{'0'}};
        int res3 = solver.maximalSquare(mat3);
        assert res3 == 0 : "Expected 0, got " + res3;
        System.out.println("Test 3: All zeroes -> " + res3 + " (Passed)");

        // Test 4: All ones 3x3 -> 9
        char[][] mat4 = {
            {'1', '1', '1'},
            {'1', '1', '1'},
            {'1', '1', '1'}
        };
        int res4 = solver.maximalSquare(mat4);
        assert res4 == 9 : "Expected 9, got " + res4;
        System.out.println("Test 4: 3x3 all ones -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
