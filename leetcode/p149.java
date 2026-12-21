package leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 149: Max Points on a Line
 * https://leetcode.com/problems/max-points-on-a-line/
 *
 * Given an array of points where points[i] = [xi, yi] represents a point on the X-Y plane,
 * return the maximum number of points that lie on the same straight line.
 */
public class p149 {

    /**
     * Anchor Enumeration + Canonical GCD-Reduced Slope Packing.
     *
     * Avoids floating-point precision loss by dividing (dx, dy) by gcd(|dx|, |dy|),
     * normalizing sign (dx > 0, or dx == 0 && dy == 1), and packing into a 64-bit key.
     *
     * Time Complexity: O(n^2) amortized (with O(log C) GCD reduction)
     * Space Complexity: O(n) for the per-anchor slope frequency map
     */
    public int maxPoints(int[][] points) {
        if (points == null) {
            return 0;
        }
        int n = points.length;
        if (n <= 2) {
            return n;
        }

        int maxPoints = 1;

        for (int i = 0; i < n; i++) {
            // Early stop if remaining points cannot exceed maxPoints
            if (n - i <= maxPoints) {
                break;
            }

            Map<Long, Integer> slopeCounts = new HashMap<>();
            int duplicates = 0;
            int localMax = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];

                if (dx == 0 && dy == 0) {
                    duplicates++;
                    continue;
                }

                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;

                // Canonicalize direction: ensure dx > 0, or (dx == 0 && dy == 1)
                if (dx < 0) {
                    dx = -dx;
                    dy = -dy;
                } else if (dx == 0) {
                    dy = 1;
                }

                long key = ((long) dx << 32) | (dy & 0xFFFFFFFFL);
                int count = slopeCounts.getOrDefault(key, 0) + 1;
                slopeCounts.put(key, count);
                if (count > localMax) {
                    localMax = count;
                }
            }

            maxPoints = Math.max(maxPoints, localMax + duplicates + 1);
        }

        return maxPoints;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 149: Max Points on a Line...");
        p149 solver = new p149();

        // Test 1: [[1,1],[2,2],[3,3]] -> 3
        int[][] pts1 = {{1, 1}, {2, 2}, {3, 3}};
        int res1 = solver.maxPoints(pts1);
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: Diagonal 3 points -> " + res1 + " (Passed)");

        // Test 2: [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]] -> 4
        int[][] pts2 = {{1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}};
        int res2 = solver.maxPoints(pts2);
        assert res2 == 4 : "Expected 4, got " + res2;
        System.out.println("Test 2: Negative slope line of 4 -> " + res2 + " (Passed)");

        // Test 3: Vertical and horizontal lines [[0,0],[0,1],[0,2],[1,0],[2,0]] -> 3
        int[][] pts3 = {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {2, 0}};
        int res3 = solver.maxPoints(pts3);
        assert res3 == 3 : "Expected 3, got " + res3;
        System.out.println("Test 3: Vertical/Horizontal axes -> " + res3 + " (Passed)");

        // Test 4: Single point [[0,0]] -> 1
        assert solver.maxPoints(new int[][]{{0, 0}}) == 1 : "Expected 1";
        System.out.println("Test 4: Single point -> 1 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
