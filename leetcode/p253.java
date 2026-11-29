package leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * LeetCode 253: Meeting Rooms II
 * https://leetcode.com/problems/meeting-rooms-ii/
 *
 * Given an array of meeting time intervals intervals where intervals[i] = [start_i, end_i],
 * return the minimum number of conference rooms required.
 */
public class p253 {

    public static class Interval {
        public int start;
        public int end;

        public Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    /**
     * Min-Heap / PriorityQueue Approach.
     *
     * 1. Sort intervals by start time.
     * 2. Use a min-heap to store the end times of active meetings.
     * 3. For each meeting, if the earliest ending meeting (heap top) has ended
     *    by the start of the current meeting, reuse that room (poll).
     * 4. Add the current meeting's end time to the heap.
     * 5. The heap size represents the minimum rooms needed.
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public int minMeetingRooms(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }

        // Sort intervals by starting time
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        // Min-heap tracking meeting end times
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];

            // If a room became free before or at the current meeting start time, reuse it
            if (!minHeap.isEmpty() && minHeap.peek() <= start) {
                minHeap.poll();
            }

            minHeap.offer(end);
        }

        return minHeap.size();
    }

    /**
     * Overload supporting List<Interval> for LintCode 920 / LeetCode 253
     */
    public int minMeetingRooms(Interval[] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }

        int[][] arr = new int[intervals.length][2];
        for (int i = 0; i < intervals.length; i++) {
            arr[i][0] = intervals[i].start;
            arr[i][1] = intervals[i].end;
        }
        return minMeetingRooms(arr);
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 253: Meeting Rooms II...");
        p253 solver = new p253();

        // Test 1: [[0,30],[5,10],[15,20]] -> 2
        int[][] intervals1 = {{0, 30}, {5, 10}, {15, 20}};
        int res1 = solver.minMeetingRooms(intervals1);
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: [[0,30],[5,10],[15,20]] -> " + res1 + " (Passed)");

        // Test 2: [[7,10],[2,4]] -> 1 (no overlap)
        int[][] intervals2 = {{7, 10}, {2, 4}};
        int res2 = solver.minMeetingRooms(intervals2);
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: [[7,10],[2,4]] -> " + res2 + " (Passed)");

        // Test 3: Multiple overlapping meetings [[1,4],[2,5],[3,6]] -> 3
        int[][] intervals3 = {{1, 4}, {2, 5}, {3, 6}};
        int res3 = solver.minMeetingRooms(intervals3);
        assert res3 == 3 : "Expected 3, got " + res3;
        System.out.println("Test 3: Triple overlap -> " + res3 + " (Passed)");

        // Test 4: Back-to-back meetings [[1,5],[5,10],[10,15]] -> 1 (room can be reused immediately)
        int[][] intervals4 = {{1, 5}, {5, 10}, {10, 15}};
        int res4 = solver.minMeetingRooms(intervals4);
        assert res4 == 1 : "Expected 1, got " + res4;
        System.out.println("Test 4: Back-to-back -> " + res4 + " (Passed)");

        // Test 5: Single meeting
        int[][] intervals5 = {{0, 10}};
        assert solver.minMeetingRooms(intervals5) == 1 : "Expected 1";
        System.out.println("Test 5: Single meeting -> 1 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
