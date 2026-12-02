package leetcode;

import java.util.Arrays;
import java.util.Random;

/**
 * LeetCode 973: K Closest Points to Origin
 * https://leetcode.com/problems/k-closest-points-to-origin/
 *
 * Given an array of points where points[i] = [xi, yi] represents a point on the X-Y plane
 * and an integer k, return the k closest points to the origin (0, 0).
 */
public class p973 {

    private final Random random = new Random(42);

    /**
     * Randomized Quickselect with 3-Way Partitioning (handles duplicate distances in linear time).
     *
     * Time Complexity: O(n) average, O(n^2) worst case (mitigated by random pivot & 3-way split)
     * Space Complexity: O(1) auxiliary space (in-place iterative partitioning)
     */
    public int[][] kClosest(int[][] points, int k) {
        if (points == null || k <= 0) {
            return new int[0][0];
        }
        if (k >= points.length) {
            return points;
        }

        int left = 0;
        int right = points.length - 1;
        int targetIndex = k - 1;

        while (left < right) {
            int pivotIdx = left + random.nextInt(right - left + 1);
            long pivotDist = distSquared(points[pivotIdx]);

            // 3-way partition: [left..lt-1] < pivotDist, [lt..gt] == pivotDist, [gt+1..right] > pivotDist
            int lt = left;
            int i = left;
            int gt = right;

            while (i <= gt) {
                long currDist = distSquared(points[i]);
                if (currDist < pivotDist) {
                    swap(points, lt++, i++);
                } else if (currDist > pivotDist) {
                    swap(points, i, gt--);
                } else {
                    i++;
                }
            }

            if (targetIndex < lt) {
                right = lt - 1;
            } else if (targetIndex > gt) {
                left = gt + 1;
            } else {
                break;
            }
        }

        return Arrays.copyOfRange(points, 0, k);
    }

    private long distSquared(int[] point) {
        return (long) point[0] * point[0] + (long) point[1] * point[1];
    }

    private void swap(int[][] points, int i, int j) {
        int[] temp = points[i];
        points[i] = points[j];
        points[j] = temp;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 973: K Closest Points to Origin...");
        p973 solver = new p973();

        // Test 1: points = [[1,3],[-2,2]], k = 1 -> [[-2,2]]
        int[][] points1 = {{1, 3}, {-2, 2}};
        int[][] res1 = solver.kClosest(points1, 1);
        assert res1.length == 1 && Arrays.equals(res1[0], new int[]{-2, 2}) : "Expected [[-2, 2]]";
        System.out.println("Test 1: " + Arrays.deepToString(res1) + " (Passed)");

        // Test 2: points = [[3,3],[5,-1],[-2,4]], k = 2 -> [[3,3],[-2,4]]
        int[][] points2 = {{3, 3}, {5, -1}, {-2, 4}};
        int[][] res2 = solver.kClosest(points2, 2);
        assert res2.length == 2 : "Expected 2 points";
        long maxSelectedDist = Math.max(solver.distSquared(res2[0]), solver.distSquared(res2[1]));
        assert maxSelectedDist == 20L : "Expected max squared distance 20, got " + maxSelectedDist;
        System.out.println("Test 2: " + Arrays.deepToString(res2) + " (Passed)");

        // Test 3: Duplicate distances [[1,1],[-1,1],[1,-1],[-1,-1],[2,2]], k = 3
        int[][] points3 = {{2, 2}, {1, 1}, {-1, 1}, {1, -1}, {-1, -1}};
        int[][] res3 = solver.kClosest(points3, 3);
        assert res3.length == 3 : "Expected 3 points";
        for (int[] p : res3) {
            assert solver.distSquared(p) == 2L : "All 3 closest points must have dist^2 == 2";
        }
        System.out.println("Test 3: Duplicate distances -> " + Arrays.deepToString(res3) + " (Passed)");

        // Test 4: k == points.length
        int[][] points4 = {{0, 1}, {1, 0}};
        int[][] res4 = solver.kClosest(points4, 2);
        assert res4.length == 2 : "Expected all 2 points";
        System.out.println("Test 4: k == n -> " + Arrays.deepToString(res4) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
