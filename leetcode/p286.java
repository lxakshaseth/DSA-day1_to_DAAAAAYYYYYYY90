package leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * LeetCode 286: Walls and Gates
 * https://leetcode.com/problems/walls-and-gates/
 *
 * You are given an m x n grid rooms initialized with three possible values:
 * -1: A wall or an obstacle.
 *  0: A gate.
 * INF (Integer.MAX_VALUE = 2147483647): An empty room.
 *
 * Fill each empty room with the distance to its nearest gate.
 * If it is impossible to reach a gate, it remains INF.
 */
public class p286 {

    private static final int INF = Integer.MAX_VALUE;
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    /**
     * Multi-Source Breadth-First Search (BFS) from all gates simultaneously.
     *
     * Time Complexity: O(m * n) - Each cell is enqueued and updated at most once.
     * Space Complexity: O(m * n) - Queue size in worst case.
     */
    public void wallsAndGates(int[][] rooms) {
        if (rooms == null || rooms.length == 0 || rooms[0].length == 0) {
            return;
        }

        int m = rooms.length;
        int n = rooms[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        // Step 1: Enqueue all gates (distance 0)
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (rooms[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                }
            }
        }

        // Step 2: Expand outward layer by layer; first reach is guaranteed shortest
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];

            for (int[] dir : DIRS) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < m && nc >= 0 && nc < n && rooms[nr][nc] == INF) {
                    rooms[nr][nc] = rooms[r][c] + 1;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 286: Walls and Gates...");
        p286 solver = new p286();

        // Test 1: Standard 4x4 grid
        int[][] rooms1 = {
            {INF, -1,  0,  INF},
            {INF, INF, INF, -1},
            {INF, -1, INF, -1},
            {  0, -1, INF, INF}
        };
        int[][] expected1 = {
            {3, -1, 0,  1},
            {2,  2, 1, -1},
            {1, -1, 2, -1},
            {0, -1, 3,  4}
        };
        solver.wallsAndGates(rooms1);
        assert Arrays.deepEquals(rooms1, expected1) : "Test 1 mismatch: " + Arrays.deepToString(rooms1);
        System.out.println("Test 1: 4x4 grid -> " + Arrays.deepToString(rooms1) + " (Passed)");

        // Test 2: Unreachable room walled off
        int[][] rooms2 = {
            {0, -1, INF}
        };
        int[][] expected2 = {
            {0, -1, INF}
        };
        solver.wallsAndGates(rooms2);
        assert Arrays.deepEquals(rooms2, expected2) : "Test 2 mismatch";
        System.out.println("Test 2: Unreachable room remains INF (Passed)");

        // Test 3: Single wall [-1] and no gates [[INF]]
        int[][] rooms3 = {{-1}};
        solver.wallsAndGates(rooms3);
        assert rooms3[0][0] == -1 : "Expected -1";

        int[][] rooms4 = {{INF}};
        solver.wallsAndGates(rooms4);
        assert rooms4[0][0] == INF : "Expected INF when no gates exist";
        System.out.println("Test 3: Edge cases passed!");

        System.out.println("All test cases passed successfully!");
    }
}
