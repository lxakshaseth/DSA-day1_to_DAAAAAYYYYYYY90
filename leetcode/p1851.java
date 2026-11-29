package leetcode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * LeetCode 1851: Minimum Interval to Include Each Query
 * https://leetcode.com/problems/minimum-interval-to-include-each-query/
 *
 * You are given a 2D integer array intervals and an integer array queries.
 * The answer to the j-th query is the size of the smallest interval i such that
 * left_i <= queries[j] <= right_i. The size of an interval is right_i - left_i + 1.
 * If no such interval exists, return -1.
 */
public class p1851 {

    /**
     * Offline Query Sorting + Min-Heap Sweep-Line.
     *
     * 1. Sort intervals by start point left_i.
     * 2. Sort queries ascending while preserving original index positions.
     * 3. As query point moves forward, add all starting intervals to min-heap ordered by length.
     * 4. Discard expired intervals from top of heap where right_i < query.
     * 5. Top of heap gives the minimum length valid interval for that query.
     *
     * Time Complexity: O(N log N + Q log Q)
     * Space Complexity: O(N + Q)
     */
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int q = queries.length;

        // Sort intervals by their starting coordinate
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        // Store queries as pairs of [queryValue, originalIndex] and sort by queryValue
        int[][] sortedQueries = new int[q][2];
        for (int i = 0; i < q; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, Comparator.comparingInt(a -> a[0]));

        // Min-heap storing [intervalLength, rightBound], prioritized by smallest length
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        int[] result = new int[q];
        int intervalIdx = 0;

        for (int[] queryPair : sortedQueries) {
            int queryVal = queryPair[0];
            int originalIdx = queryPair[1];

            // Add all intervals whose start is <= queryVal
            while (intervalIdx < n && intervals[intervalIdx][0] <= queryVal) {
                int left = intervals[intervalIdx][0];
                int right = intervals[intervalIdx][1];
                int len = right - left + 1;
                minHeap.offer(new int[]{len, right});
                intervalIdx++;
            }

            // Remove intervals whose right bound is strictly less than queryVal
            while (!minHeap.isEmpty() && minHeap.peek()[1] < queryVal) {
                minHeap.poll();
            }

            // Smallest valid interval covering current query
            result[originalIdx] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 1851: Minimum Interval to Include Each Query...");
        p1851 solver = new p1851();

        // Test 1: intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5] -> [3,3,1,4]
        int[][] intervals1 = {{1, 4}, {2, 4}, {3, 6}, {4, 4}};
        int[] queries1 = {2, 3, 4, 5};
        int[] res1 = solver.minInterval(intervals1, queries1);
        int[] expected1 = {3, 3, 1, 4};
        assert Arrays.equals(res1, expected1) : "Expected " + Arrays.toString(expected1) + " but got " + Arrays.toString(res1);
        System.out.println("Test 1: " + Arrays.toString(res1) + " (Passed)");

        // Test 2: intervals = [[2,3],[2,5],[1,8],[20,25]], queries = [2,19,5,22] -> [2,-1,4,6]
        int[][] intervals2 = {{2, 3}, {2, 5}, {1, 8}, {20, 25}};
        int[] queries2 = {2, 19, 5, 22};
        int[] res2 = solver.minInterval(intervals2, queries2);
        int[] expected2 = {2, -1, 4, 6};
        assert Arrays.equals(res2, expected2) : "Expected " + Arrays.toString(expected2) + " but got " + Arrays.toString(res2);
        System.out.println("Test 2: " + Arrays.toString(res2) + " (Passed)");

        // Test 3: No overlap queries
        int[][] intervals3 = {{5, 10}};
        int[] queries3 = {1, 15};
        int[] res3 = solver.minInterval(intervals3, queries3);
        int[] expected3 = {-1, -1};
        assert Arrays.equals(res3, expected3) : "Expected [-1, -1]";
        System.out.println("Test 3: No overlap -> [-1, -1] (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
