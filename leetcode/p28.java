package leetcode;

/**
 * LeetCode 28: Find the Index of the First Occurrence in a String
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 * Given two strings needle and haystack, return the index of the first occurrence
 * of needle in haystack, or -1 if needle is not part of haystack.
 */
public class p28 {

    /**
     * Knuth-Morris-Pratt (KMP) String Matching Algorithm.
     *
     * Builds the Longest Prefix-Suffix (LPS) table for needle to avoid redundant backtracking
     * in haystack upon mismatch.
     *
     * Time Complexity: O(n + m) where n = haystack.length(), m = needle.length()
     * Space Complexity: O(m) for the LPS table
     */
    public int strStr(String haystack, String needle) {
        if (needle == null || needle.isEmpty()) {
            return 0;
        }
        if (haystack == null || haystack.length() < needle.length()) {
            return -1;
        }

        int n = haystack.length();
        int m = needle.length();
        int[] lps = buildLps(needle);

        int i = 0; // pointer in haystack
        int j = 0; // pointer in needle

        while (i < n) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    return i - m;
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }

        return -1;
    }

    private int[] buildLps(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }

        return lps;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 28: Find the Index of the First Occurrence in a String...");
        p28 solver = new p28();

        // Test 1: "sadbutsad", needle = "sad" -> 0
        assert solver.strStr("sadbutsad", "sad") == 0 : "Expected 0";
        System.out.println("Test 1: 'sadbutsad' / 'sad' -> 0 (Passed)");

        // Test 2: "leetcode", needle = "leeto" -> -1
        assert solver.strStr("leetcode", "leeto") == -1 : "Expected -1";
        System.out.println("Test 2: 'leetcode' / 'leeto' -> -1 (Passed)");

        // Test 3: Partial repeated prefix overlap ("mississippi", "issip" -> 4)
        assert solver.strStr("mississippi", "issip") == 4 : "Expected 4";
        System.out.println("Test 3: 'mississippi' / 'issip' -> 4 (Passed)");

        // Test 4: KMP LPS fallback test ("abababca", "ababca" -> 2)
        assert solver.strStr("abababca", "ababca") == 2 : "Expected 2";
        System.out.println("Test 4: 'abababca' / 'ababca' -> 2 (Passed)");

        // Test 5: Needle longer than haystack -> -1
        assert solver.strStr("abc", "abcd") == -1 : "Expected -1";
        System.out.println("Test 5: Needle longer than haystack -> -1 (Passed)");

        // Test 6: Single char match & empty needle
        assert solver.strStr("a", "a") == 0 : "Expected 0";
        assert solver.strStr("abc", "") == 0 : "Expected 0";
        System.out.println("Test 6: Single char & empty needle (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
