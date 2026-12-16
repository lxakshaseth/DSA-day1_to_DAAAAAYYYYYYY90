package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 216: Combination Sum III
 * https://leetcode.com/problems/combination-sum-iii/
 *
 * Find all valid combinations of k numbers that sum up to n such that:
 * - Only numbers 1 through 9 are used.
 * - Each number is used at most once.
 */
public class p216 {

    /**
     * Backtracking with Upper-Bound & Remaining-Sum Pruning.
     *
     * Explores strictly increasing digits in [1..9] while pruning branches where
     * remaining digits are insufficient or the current digit exceeds remainingSum.
     *
     * Time Complexity: O(k * C(9, k)) <= O(1) bounded search space
     * Space Complexity: O(k) recursion stack and path buffer
     */
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        if (k <= 0 || k > 9 || n <= 0 || n > 45) {
            return result;
        }

        backtrack(1, k, n, new ArrayList<>(k), result);
        return result;
    }

    private void backtrack(int start, int remainingCount, int remainingSum,
                           List<Integer> current, List<List<Integer>> result) {
        if (remainingCount == 0) {
            if (remainingSum == 0) {
                result.add(new ArrayList<>(current));
            }
            return;
        }

        int maxStart = 9 - remainingCount + 1;
        for (int digit = start; digit <= maxStart; digit++) {
            if (digit > remainingSum) {
                break; // Prune: remaining digits are strictly larger
            }
            current.add(digit);
            backtrack(digit + 1, remainingCount - 1, remainingSum - digit, current, result);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 216: Combination Sum III...");
        p216 solver = new p216();

        // Test 1: k = 3, n = 7 -> [[1,2,4]]
        List<List<Integer>> res1 = solver.combinationSum3(3, 7);
        assert res1.equals(List.of(List.of(1, 2, 4))) : "Expected [[1,2,4]], got " + res1;
        System.out.println("Test 1: k=3, n=7 -> " + res1 + " (Passed)");

        // Test 2: k = 3, n = 9 -> [[1,2,6],[1,3,5],[2,3,4]]
        List<List<Integer>> res2 = solver.combinationSum3(3, 9);
        assert res2.size() == 3 : "Expected 3 combinations, got " + res2;
        assert res2.containsAll(List.of(List.of(1, 2, 6), List.of(1, 3, 5), List.of(2, 3, 4)));
        System.out.println("Test 2: k=3, n=9 -> " + res2 + " (Passed)");

        // Test 3: Impossible sum k = 4, n = 1 -> []
        List<List<Integer>> res3 = solver.combinationSum3(4, 1);
        assert res3.isEmpty() : "Expected [], got " + res3;
        System.out.println("Test 3: k=4, n=1 -> [] (Passed)");

        // Test 4: Maximum possible k = 9, n = 45 -> [[1..9]]
        List<List<Integer>> res4 = solver.combinationSum3(9, 45);
        assert res4.equals(List.of(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9))) : "Expected [1..9], got " + res4;
        System.out.println("Test 4: k=9, n=45 -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
