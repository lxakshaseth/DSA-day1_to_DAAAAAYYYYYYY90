package leetcode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 210: Course Schedule II
 * https://leetcode.com/problems/course-schedule-ii/
 *
 * Given numCourses and prerequisite pairs [course, prereq], return a valid ordering
 * to finish all courses, or an empty array if a cycle makes completion impossible.
 */
public class p210 {

    /**
     * Kahn's Algorithm (BFS Topological Sort).
     *
     * Tracks in-degrees for every course. Courses with zero remaining prerequisites
     * enter the BFS queue; if fewer than numCourses are processed, a cycle exists.
     *
     * Time Complexity: O(V + E)
     * Space Complexity: O(V + E)
     */
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        if (numCourses <= 0) {
            return new int[0];
        }

        List<List<Integer>> adj = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        int[] inDegree = new int[numCourses];
        if (prerequisites != null) {
            for (int[] edge : prerequisites) {
                int course = edge[0];
                int prereq = edge[1];
                adj.get(prereq).add(course);
                inDegree[course]++;
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int[] order = new int[numCourses];
        int idx = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order[idx++] = curr;

            for (int next : adj.get(curr)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return idx == numCourses ? order : new int[0];
    }

    private static boolean isValidTopologicalOrder(int numCourses, int[][] prerequisites, int[] order) {
        if (order.length != numCourses) {
            return false;
        }
        int[] pos = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            pos[order[i]] = i;
        }
        for (int[] p : prerequisites) {
            if (pos[p[1]] >= pos[p[0]]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 210: Course Schedule II...");
        p210 solver = new p210();

        // Test 1: numCourses = 2, [[1, 0]] -> [0, 1]
        int[][] pre1 = {{1, 0}};
        int[] res1 = solver.findOrder(2, pre1);
        assert Arrays.equals(res1, new int[]{0, 1}) : "Test 1 failed";
        System.out.println("Test 1: " + Arrays.toString(res1) + " (Passed)");

        // Test 2: numCourses = 4, [[1,0],[2,0],[3,1],[3,2]]
        int[][] pre2 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        int[] res2 = solver.findOrder(4, pre2);
        assert isValidTopologicalOrder(4, pre2, res2) : "Test 2 invalid order: " + Arrays.toString(res2);
        System.out.println("Test 2: " + Arrays.toString(res2) + " (Passed)");

        // Test 3: Cycle [[0,1],[1,0]] -> []
        int[][] pre3 = {{0, 1}, {1, 0}};
        int[] res3 = solver.findOrder(2, pre3);
        assert res3.length == 0 : "Expected empty array on cycle";
        System.out.println("Test 3: Cycle detected -> [] (Passed)");

        // Test 4: Single course, no prerequisites
        assert Arrays.equals(solver.findOrder(1, new int[][]{}), new int[]{0}) : "Test 4 failed";
        System.out.println("Test 4: Single course -> [0] (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
