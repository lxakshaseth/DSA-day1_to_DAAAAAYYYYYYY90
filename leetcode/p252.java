package leetcode;

import java.util.Arrays;
import java.util.Comparator;

/**
 * LeetCode 252: Meeting Rooms
 * https://leetcode.com/problems/meeting-rooms/
 *
 * Given an array of meeting time intervals where intervals[i] = [start_i, end_i],
 * determine if a person could attend all meetings (i.e. no two intervals overlap).
 */
public class p252 {

    public static class Interval {
        public int start;
        public int end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    /**
     * Sorting & Adjacent Overlap Check.
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(1) auxiliary space (or O(log n) for sorting recursion stack)
     */
    public boolean canAttendMeetings(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return true;
        }

        // Sort intervals by their start time
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        // Check if any meeting starts before the previous meeting ends
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false; // Overlap detected
            }
        }

        return true;
    }

    /**
     * Overload supporting Interval class for LintCode 919 / LeetCode 252
     */
    public boolean canAttendMeetings(Interval[] intervals) {
        if (intervals == null || intervals.length <= 1) {
            return true;
        }

        int[][] arr = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            arr[i][0] = intervals[i].start;
            arr[i][1] = intervals[i].end;
        }
        return canAttendMeetings(arr);
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 252: Meeting Rooms...");
        p252 solver = new p252();

        // Test 1: [[0,30],[5,10],[15,20]] -> false (overlap [0,30] and [5,10])
        int[][] intervals1 = {{0, 30}, {5, 10}, {15, 20}};
        boolean res1 = solver.canAttendMeetings(intervals1);
        assert !res1 : "Expected false for overlapping meetings";
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: [[7,10],[2,4]] -> true (no overlap)
        int[][] intervals2 = {{7, 10}, {2, 4}};
        boolean res2 = solver.canAttendMeetings(intervals2);
        assert res2 : "Expected true for non-overlapping meetings";
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: Back-to-back meetings [[1,5],[5,10],[10,15]] -> true (start at exact end is valid)
        int[][] intervals3 = {{1, 5}, {5, 10}, {10, 15}};
        boolean res3 = solver.canAttendMeetings(intervals3);
        assert res3 : "Expected true for back-to-back meetings";
        System.out.println("Test 3: " + res3 + " (Passed)");

        // Test 4: Empty and single meeting
        assert solver.canAttendMeetings(new int[][]{}) : "Expected true for empty array";
        assert solver.canAttendMeetings(new int[][]{{1, 2}}) : "Expected true for single meeting";
        System.out.println("Test 4: Empty / single meeting -> true (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
