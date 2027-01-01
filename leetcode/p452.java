package leetcode;

import java.util.Arrays;
import java.util.Comparator;

/**
 * LeetCode 452: Minimum Number of Arrows to Burst Balloons
 * https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 *
 * Given intervals points[i] = [x_start, x_end] representing balloons, return the
 * minimum number of arrows that must be shot to burst all balloons.
 */
public class p452 {

    /**
     * Greedy End-Coordinate Interval Scheduling.
     *
     * Sorts balloons ascending by their ending X-coordinate using overflow-safe comparison
     * (Integer.compare). Shoots each arrow at the right boundary of the earliest-ending
     * unburst balloon, greedily bursting all overlapping balloons until a gap appears.
     *
     * Time Complexity: O(n log n) due to sorting
     * Space Complexity: O(1) auxiliary space (excluding sorting stack)
     */
    public int findMinArrowShots(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }

        Arrays.sort(points, Comparator.comparingInt(a -> a[1]));

        int arrows = 1;
        int arrowPos = points[0][1];

        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > arrowPos) {
                arrows++;
                arrowPos = points[i][1];
            }
        }

        return arrows;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 452: Minimum Number of Arrows to Burst Balloons...");
        p452 solver = new p452();

        // Test 1: [[10,16],[2,8],[1,6],[7,12]] -> 2 (x=6 bursts [1,6],[2,8]; x=12 bursts [7,12],[10,16])
        int res1 = solver.findMinArrowShots(new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}});
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: Overlapping groups -> " + res1 + " (Passed)");

        // Test 2: Disjoint balloons [[1,2],[3,4],[5,6],[7,8]] -> 4
        int res2 = solver.findMinArrowShots(new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}});
        assert res2 == 4 : "Expected 4, got " + res2;
        System.out.println("Test 2: Disjoint balloons -> " + res2 + " (Passed)");

        // Test 3: Touching boundaries [[1,2],[2,3],[3,4],[4,5]] -> 2 (x=2 bursts first 2, x=4 bursts last 2)
        int res3 = solver.findMinArrowShots(new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}});
        assert res3 == 2 : "Expected 2, got " + res3;
        System.out.println("Test 3: Touching boundaries -> " + res3 + " (Passed)");

        // Test 4: Signed 32-bit overflow comparator guard
        int res4 = solver.findMinArrowShots(new int[][]{
            {-2147483646, -2147483645},
            {2147483646, 2147483647}
        });
        assert res4 == 2 : "Expected 2, got " + res4;
        System.out.println("Test 4: Integer min/max overflow guard -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
