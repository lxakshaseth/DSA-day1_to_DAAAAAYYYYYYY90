package leetcode;

/**
 * LeetCode 135: Candy
 * https://leetcode.com/problems/candy/
 *
 * There are n children standing in a line, each assigned a rating value.
 * Each child must receive at least 1 candy, and children with a higher rating
 * must get more candies than their adjacent neighbors.
 * Return the minimum number of candies needed.
 */
public class p135 {

    /**
     * Single-Pass Constant-Space Peak/Valley Slope Tracking.
     *
     * Tracks ascending (`up`), descending (`down`), and last `peak` slope lengths
     * in one pass so candies are allocated minimally in O(1) space.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int candy(int[] ratings) {
        if (ratings == null || ratings.length == 0) {
            return 0;
        }

        int totalCandies = 1;
        int up = 0;
        int down = 0;
        int peak = 0;

        for (int i = 1; i < ratings.length; i++) {
            if (ratings[i] > ratings[i - 1]) {
                up++;
                peak = up;
                down = 0;
                totalCandies += 1 + up;
            } else if (ratings[i] == ratings[i - 1]) {
                up = 0;
                down = 0;
                peak = 0;
                totalCandies += 1;
            } else {
                up = 0;
                down++;
                // If descending run hasn't exceeded the previous peak, peak already covers it
                totalCandies += 1 + down + (peak >= down ? -1 : 0);
            }
        }

        return totalCandies;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 135: Candy...");
        p135 solver = new p135();

        // Test 1: [1, 0, 2] -> 5 ([2, 1, 2])
        int res1 = solver.candy(new int[]{1, 0, 2});
        assert res1 == 5 : "Expected 5, got " + res1;
        System.out.println("Test 1: [1, 0, 2] -> " + res1 + " (Passed)");

        // Test 2: [1, 2, 2] -> 4 ([1, 2, 1])
        int res2 = solver.candy(new int[]{1, 2, 2});
        assert res2 == 4 : "Expected 4, got " + res2;
        System.out.println("Test 2: [1, 2, 2] -> " + res2 + " (Passed)");

        // Test 3: [1, 2, 87, 87, 87, 2, 1] -> 13 ([1, 2, 3, 1, 3, 2, 1])
        int res3 = solver.candy(new int[]{1, 2, 87, 87, 87, 2, 1});
        assert res3 == 13 : "Expected 13, got " + res3;
        System.out.println("Test 3: Plateau & slopes -> " + res3 + " (Passed)");

        // Test 4: Asymmetric peak with longer descent [1, 3, 4, 5, 2, 1, 0, -1] -> 21
        int res4 = solver.candy(new int[]{1, 3, 4, 5, 2, 1, 0, -1});
        assert res4 == 21 : "Expected 21, got " + res4;
        System.out.println("Test 4: Long descent pushing peak -> " + res4 + " (Passed)");

        // Test 5: Single child [10] -> 1
        assert solver.candy(new int[]{10}) == 1 : "Expected 1";
        System.out.println("Test 5: Single child -> 1 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
