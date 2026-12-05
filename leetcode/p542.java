package leetcode;

import java.util.Arrays;

/**
 * LeetCode 542: 01 Matrix
 * https://leetcode.com/problems/01-matrix/
 *
 * Given an m x n binary matrix mat, return the distance of the nearest 0 for each cell.
 * The distance between two adjacent cells is 1.
 */
public class p542 {

    /**
     * Two-Pass Dynamic Programming (Top-Left then Bottom-Right).
     *
     * Since there are no obstacles in the grid, any shortest Manhattan path from a 0
     * to a 1 can be decomposed into a Pass-1 segment (Down/Right) followed by a
     * Pass-2 segment (Up/Left).
     *
     * Time Complexity: O(m * n)
     * Space Complexity: O(1) auxiliary space (excluding returned distance matrix)
     */
    public int[][] updateMatrix(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return new int[0][0];
        }

        int m = mat.length;
        int n = mat[0].length;
        int inf = m + n; // Maximum possible Manhattan distance is (m - 1) + (n - 1) < m + n
        int[][] dist = new int[m][n];

        // Pass 1: Initialize and propagate distances from Top and Left
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 0) {
                    dist[r][c] = 0;
                } else {
                    int minVal = inf;
                    if (r > 0) {
                        minVal = Math.min(minVal, dist[r - 1][c] + 1);
                    }
                    if (c > 0) {
                        minVal = Math.min(minVal, dist[r][c - 1] + 1);
                    }
                    dist[r][c] = minVal;
                }
            }
        }

        // Pass 2: Propagate distances from Bottom and Right
        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                if (dist[r][c] > 0) {
                    if (r + 1 < m) {
                        dist[r][c] = Math.min(dist[r][c], dist[r + 1][c] + 1);
                    }
                    if (c + 1 < n) {
                        dist[r][c] = Math.min(dist[r][c], dist[r][c + 1] + 1);
                    }
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 542: 01 Matrix...");
        p542 solver = new p542();

        // Test 1: [[0,0,0],[0,1,0],[0,0,0]] -> [[0,0,0],[0,1,0],[0,0,0]]
        int[][] mat1 = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] exp1 = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] res1 = solver.updateMatrix(mat1);
        assert Arrays.deepEquals(res1, exp1) : "Test 1 mismatch";
        System.out.println("Test 1: " + Arrays.deepToString(res1) + " (Passed)");

        // Test 2: [[0,0,0],[0,1,0],[1,1,1]] -> [[0,0,0],[0,1,0],[1,2,1]]
        int[][] mat2 = {{0, 0, 0}, {0, 1, 0}, {1, 1, 1}};
        int[][] exp2 = {{0, 0, 0}, {0, 1, 0}, {1, 2, 1}};
        int[][] res2 = solver.updateMatrix(mat2);
        assert Arrays.deepEquals(res2, exp2) : "Test 2 mismatch";
        System.out.println("Test 2: " + Arrays.deepToString(res2) + " (Passed)");

        // Test 3: Single 0 at top-right corner [[1,1,0],[1,1,1],[1,1,1]]
        int[][] mat3 = {{1, 1, 0}, {1, 1, 1}, {1, 1, 1}};
        int[][] exp3 = {{2, 1, 0}, {3, 2, 1}, {4, 3, 2}};
        int[][] res3 = solver.updateMatrix(mat3);
        assert Arrays.deepEquals(res3, exp3) : "Test 3 mismatch: " + Arrays.deepToString(res3);
        System.out.println("Test 3: Corner 0 at top-right -> " + Arrays.deepToString(res3) + " (Passed)");

        // Test 4: Single cell [[0]]
        int[][] mat4 = {{0}};
        assert Arrays.deepEquals(solver.updateMatrix(mat4), new int[][]{{0}}) : "Test 4 mismatch";
        System.out.println("Test 4: Single cell [[0]] -> [[0]] (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
