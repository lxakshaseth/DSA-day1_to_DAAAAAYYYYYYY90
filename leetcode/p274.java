package leetcode;

/**
 * LeetCode 274: H-Index
 * https://leetcode.com/problems/h-index/
 *
 * Given an array of integers citations where citations[i] is the number of citations
 * a researcher received for their ith paper, return the researcher's h-index.
 */
public class p274 {

    /**
     * Bucket Counting Sort (Clamped at n).
     *
     * Since h-index is bounded above by n = citations.length, all citation counts >= n
     * are grouped into bucket[n]. Scanning backward accumulates papers with >= h citations;
     * the first h with cumulative papers >= h is the exact H-index.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int hIndex(int[] citations) {
        if (citations == null || citations.length == 0) {
            return 0;
        }

        int n = citations.length;
        int[] buckets = new int[n + 1];

        for (int c : citations) {
            buckets[Math.min(c, n)]++;
        }

        int papers = 0;
        for (int h = n; h >= 0; h--) {
            papers += buckets[h];
            if (papers >= h) {
                return h;
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 274: H-Index...");
        p274 solver = new p274();

        // Test 1: [3, 0, 6, 1, 5] -> 3
        int res1 = solver.hIndex(new int[]{3, 0, 6, 1, 5});
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: [3,0,6,1,5] -> " + res1 + " (Passed)");

        // Test 2: [1, 3, 1] -> 1
        int res2 = solver.hIndex(new int[]{1, 3, 1});
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: [1,3,1] -> " + res2 + " (Passed)");

        // Test 3: All zeros [0, 0, 0] -> 0
        int res3 = solver.hIndex(new int[]{0, 0, 0});
        assert res3 == 0 : "Expected 0, got " + res3;
        System.out.println("Test 3: [0,0,0] -> " + res3 + " (Passed)");

        // Test 4: High citations [100, 200, 300] -> 3
        int res4 = solver.hIndex(new int[]{100, 200, 300});
        assert res4 == 3 : "Expected 3, got " + res4;
        System.out.println("Test 4: [100,200,300] -> " + res4 + " (Passed)");

        // Test 5: Single paper [0] -> 0 and [10] -> 1
        assert solver.hIndex(new int[]{0}) == 0 : "Expected 0";
        assert solver.hIndex(new int[]{10}) == 1 : "Expected 1";
        System.out.println("Test 5: Single paper cases (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
