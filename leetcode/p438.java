package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 438: Find All Anagrams in a String
 * https://leetcode.com/problems/find-all-anagrams-in-a-string/
 *
 * Given two strings s and p, return an array of all the start indices of p's anagrams in s.
 */
public class p438 {

    /**
     * Fixed-Size Sliding Window with 26-Letter Matches Counter.
     *
     * Maintains the count of characters whose frequencies match exactly between p
     * and the current sliding window in s, enabling O(1) window transitions.
     *
     * Time Complexity: O(n) where n = s.length()
     * Space Complexity: O(1) auxiliary space (26-element frequency arrays)
     */
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s == null || p == null || s.length() < p.length()) {
            return result;
        }

        int sLen = s.length();
        int pLen = p.length();

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        for (int i = 0; i < pLen; i++) {
            pCount[p.charAt(i) - 'a']++;
            sCount[s.charAt(i) - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (pCount[i] == sCount[i]) {
                matches++;
            }
        }

        if (matches == 26) {
            result.add(0);
        }

        for (int i = 0; i < sLen - pLen; i++) {
            int inIdx = s.charAt(i + pLen) - 'a';
            sCount[inIdx]++;
            if (sCount[inIdx] == pCount[inIdx]) {
                matches++;
            } else if (sCount[inIdx] == pCount[inIdx] + 1) {
                matches--;
            }

            int outIdx = s.charAt(i) - 'a';
            sCount[outIdx]--;
            if (sCount[outIdx] == pCount[outIdx]) {
                matches++;
            } else if (sCount[outIdx] == pCount[outIdx] - 1) {
                matches--;
            }

            if (matches == 26) {
                result.add(i + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 438: Find All Anagrams in a String...");
        p438 solver = new p438();

        // Test 1: s = "cbaebabacd", p = "abc" -> [0, 6]
        List<Integer> res1 = solver.findAnagrams("cbaebabacd", "abc");
        assert res1.equals(List.of(0, 6)) : "Expected [0, 6], got " + res1;
        System.out.println("Test 1: 'cbaebabacd' / 'abc' -> " + res1 + " (Passed)");

        // Test 2: s = "abab", p = "ab" -> [0, 1, 2]
        List<Integer> res2 = solver.findAnagrams("abab", "ab");
        assert res2.equals(List.of(0, 1, 2)) : "Expected [0, 1, 2], got " + res2;
        System.out.println("Test 2: 'abab' / 'ab' -> " + res2 + " (Passed)");

        // Test 3: p longer than s -> []
        List<Integer> res3 = solver.findAnagrams("a", "ab");
        assert res3.isEmpty() : "Expected [], got " + res3;
        System.out.println("Test 3: p longer than s -> [] (Passed)");

        // Test 4: No anagrams present -> []
        List<Integer> res4 = solver.findAnagrams("abcdefg", "xyz");
        assert res4.isEmpty() : "Expected [], got " + res4;
        System.out.println("Test 4: No match -> [] (Passed)");

        // Test 5: Duplicate characters s = "baa", p = "aa" -> [1]
        List<Integer> res5 = solver.findAnagrams("baa", "aa");
        assert res5.equals(List.of(1)) : "Expected [1], got " + res5;
        System.out.println("Test 5: 'baa' / 'aa' -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
