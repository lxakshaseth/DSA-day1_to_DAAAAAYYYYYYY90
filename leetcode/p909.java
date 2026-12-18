package leetcode;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * LeetCode 909: Snakes and Ladders
 * https://leetcode.com/problems/snakes-and-ladders/
 *
 * Return the least number of moves required to reach the square n^2 on a Boustrophedon-numbered
 * n x n board with 6-sided dice rolls, snakes, and ladders, or -1 if unreachable.
 */
public class p909 {

    /**
     * Breadth-First Search (BFS) with Boustrophedon Coordinate Mapping.
     *
     * Time Complexity: O(n^2) - Each square [1..n^2] is enqueued at most once.
     * Space Complexity: O(n^2) for visited state array and BFS queue.
     */
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;

        boolean[] visited = new boolean[target + 1];
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        visited[1] = true;

        int moves = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            for (int k = 0; k < levelSize; k++) {
                int curr = queue.poll();
                if (curr == target) {
                    return moves;
                }

                for (int dice = 1; dice <= 6; dice++) {
                    int next = curr + dice;
                    if (next > target) {
                        break;
                    }

                    int rowFromBottom = (next - 1) / n;
                    int row = n - 1 - rowFromBottom;
                    int colInRow = (next - 1) % n;
                    int col = (rowFromBottom & 1) == 0 ? colInRow : (n - 1 - colInRow);

                    int dest = (board[row][col] == -1) ? next : board[row][col];

                    if (!visited[dest]) {
                        visited[dest] = true;
                        queue.offer(dest);
                    }
                }
            }

            moves++;
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 909: Snakes and Ladders...");
        p909 solver = new p909();

        // Test 1: Classic 6x6 board -> 4 moves
        int[][] board1 = {
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 35, -1, -1, 13, -1},
            {-1, -1, -1, -1, -1, -1},
            {-1, 15, -1, -1, -1, -1}
        };
        int res1 = solver.snakesAndLadders(board1);
        assert res1 == 4 : "Expected 4, got " + res1;
        System.out.println("Test 1: 6x6 board -> " + res1 + " (Passed)");

        // Test 2: 2x2 board [[-1,-1],[-1,3]] -> 1
        int[][] board2 = {{-1, -1}, {-1, 3}};
        int res2 = solver.snakesAndLadders(board2);
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: 2x2 board -> " + res2 + " (Passed)");

        // Test 3: Snakes blocking all access to the upper half
        // Squares 9..16 all redirect back to 1, making square 16 unreachable
        int[][] board3 = {
            { 1,  1,  1,  1},
            { 1,  1,  1,  1},
            {-1, -1, -1, -1},
            {-1, -1, -1, -1}
        };
        int res3 = solver.snakesAndLadders(board3);
        assert res3 == -1 : "Expected -1 for inescapable loop, got " + res3;
        System.out.println("Test 3: Unreachable target -> " + res3 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
