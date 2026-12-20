package leetcode;

/**
 * LeetCode 137: Single Number II
 * https://leetcode.com/problems/single-number-ii/
 *
 * Given an integer array nums where every element appears three times except for one,
 * which appears exactly once. Find the single element and return it.
 * Must run in O(n) time and O(1) extra space.
 */
public class p137 {

    /**
     * Bitwise Two-State Mod-3 Counter (Finite State Automaton).
     *
     * Tracks bit counts modulo 3 across all 32 bit positions simultaneously:
     * State transitions on incoming 1-bit: (twos, ones): 00 -> 01 -> 10 -> 00.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int singleNumber(int[] nums) {
        int ones = 0;
        int twos = 0;

        for (int num : nums) {
            ones = (ones ^ num) & ~twos;
            twos = (twos ^ num) & ~ones;
        }

        return ones;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 137: Single Number II...");
        p137 solver = new p137();

        // Test 1: [2, 2, 3, 2] -> 3
        int res1 = solver.singleNumber(new int[]{2, 2, 3, 2});
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: [2, 2, 3, 2] -> " + res1 + " (Passed)");

        // Test 2: [0, 1, 0, 1, 0, 1, 99] -> 99
        int res2 = solver.singleNumber(new int[]{0, 1, 0, 1, 0, 1, 99});
        assert res2 == 99 : "Expected 99, got " + res2;
        System.out.println("Test 2: [0, 1, 0, 1, 0, 1, 99] -> " + res2 + " (Passed)");

        // Test 3: Negative values & MIN_VALUE [-2, -2, 1, 1, 4, 1, 4, 4, -4, -2] -> -4
        int res3 = solver.singleNumber(new int[]{-2, -2, 1, 1, 4, 1, 4, 4, -4, -2});
        assert res3 == -4 : "Expected -4, got " + res3;
        System.out.println("Test 3: Negative elements -> " + res3 + " (Passed)");

        // Test 4: Single element [Integer.MIN_VALUE] -> Integer.MIN_VALUE
        int res4 = solver.singleNumber(new int[]{Integer.MIN_VALUE});
        assert res4 == Integer.MIN_VALUE : "Expected Integer.MIN_VALUE, got " + res4;
        System.out.println("Test 4: Integer.MIN_VALUE -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
