package leetcode;

/**
 * LeetCode 169: Majority Element
 * https://leetcode.com/problems/majority-element/
 *
 * Given an array nums of size n, return the majority element.
 * The majority element is the element that appears more than floor(n / 2) times.
 */
public class p169 {

    /**
     * Boyer-Moore Voting Algorithm.
     *
     * Maintains a running candidate and net vote count. Since the majority element occurs
     * strictly more than n / 2 times, all pairwise cancellations against minority elements
     * leave the majority element as the final surviving candidate.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        return candidate;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 169: Majority Element...");
        p169 solver = new p169();

        // Test 1: [3, 2, 3] -> 3
        int res1 = solver.majorityElement(new int[]{3, 2, 3});
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: [3, 2, 3] -> " + res1 + " (Passed)");

        // Test 2: [2, 2, 1, 1, 1, 2, 2] -> 2
        int res2 = solver.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2});
        assert res2 == 2 : "Expected 2, got " + res2;
        System.out.println("Test 2: [2, 2, 1, 1, 1, 2, 2] -> " + res2 + " (Passed)");

        // Test 3: Single element [42] -> 42
        int res3 = solver.majorityElement(new int[]{42});
        assert res3 == 42 : "Expected 42, got " + res3;
        System.out.println("Test 3: [42] -> " + res3 + " (Passed)");

        // Test 4: Negative numbers [-1, -1, 2147483647] -> -1
        int res4 = solver.majorityElement(new int[]{-1, -1, 2147483647});
        assert res4 == -1 : "Expected -1, got " + res4;
        System.out.println("Test 4: [-1, -1, 2147483647] -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
