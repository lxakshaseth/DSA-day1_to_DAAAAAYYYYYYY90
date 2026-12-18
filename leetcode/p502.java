package leetcode;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * LeetCode 502: IPO
 * https://leetcode.com/problems/ipo/
 *
 * Given n projects where project i has pure profit profits[i] and minimum capital
 * requirement capital[i], pick at most k distinct projects starting with initial capital w
 * to maximize final capital.
 */
public class p502 {

    /**
     * Capital Sorting + Max-Heap Greedy Profit Selection.
     *
     * Sorts projects ascending by required capital. On each of up to k steps,
     * unlocks all newly affordable projects into a max-heap ordered by profit,
     * then greedily executes the highest-profit project.
     *
     * Time Complexity: O(n log n + k log n)
     * Space Complexity: O(n) for project sorting and max-heap
     */
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        if (profits == null || capital == null || profits.length == 0 || k <= 0) {
            return w;
        }

        int n = profits.length;
        int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }

        // Sort projects ascending by minimum capital requirement
        Arrays.sort(projects, Comparator.comparingInt(a -> a[0]));

        // Max-Heap storing profits of currently affordable projects
        PriorityQueue<Integer> maxProfitHeap = new PriorityQueue<>(Collections.reverseOrder());
        int idx = 0;

        for (int step = 0; step < k; step++) {
            while (idx < n && projects[idx][0] <= w) {
                maxProfitHeap.offer(projects[idx][1]);
                idx++;
            }

            if (maxProfitHeap.isEmpty()) {
                break; // No affordable projects remain
            }

            w += maxProfitHeap.poll();
        }

        return w;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 502: IPO...");
        p502 solver = new p502();

        // Test 1: k = 2, w = 0, profits = [1,2,3], capital = [0,1,1] -> 4
        int res1 = solver.findMaximizedCapital(2, 0, new int[]{1, 2, 3}, new int[]{0, 1, 1});
        assert res1 == 4 : "Expected 4, got " + res1;
        System.out.println("Test 1: k=2, w=0 -> " + res1 + " (Passed)");

        // Test 2: k = 3, w = 0, profits = [1,2,3], capital = [0,1,2] -> 6
        int res2 = solver.findMaximizedCapital(3, 0, new int[]{1, 2, 3}, new int[]{0, 1, 2});
        assert res2 == 6 : "Expected 6, got " + res2;
        System.out.println("Test 2: k=3, w=0 -> " + res2 + " (Passed)");

        // Test 3: Unaffordable initial capital -> stays w
        int res3 = solver.findMaximizedCapital(2, 0, new int[]{1, 2}, new int[]{1, 2});
        assert res3 == 0 : "Expected 0, got " + res3;
        System.out.println("Test 3: Insufficient initial capital -> " + res3 + " (Passed)");

        // Test 4: k exceeds number of projects -> takes all affordable
        int res4 = solver.findMaximizedCapital(10, 1, new int[]{5, 10, 20}, new int[]{0, 1, 10});
        assert res4 == 36 : "Expected 36, got " + res4;
        System.out.println("Test 4: k > n -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
