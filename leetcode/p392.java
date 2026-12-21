package leetcode;

/**
 * LeetCode 392: Is Subsequence
 * https://leetcode.com/problems/is-subsequence/
 *
 * Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
 */
public class p392 {

    /**
     * Two-Pointer Greedy Linear Matching.
     *
     * Advances pointer i in s whenever t.charAt(j) matches s.charAt(i),
     * always advancing j across t.
     *
     * Time Complexity: O(n) where n = t.length()
     * Space Complexity: O(1) auxiliary space
     */
    public boolean isSubsequence(String s, String t) {
        if (s == null || t == null) {
            return false;
        }
        if (s.isEmpty()) {
            return true;
        }
        if (s.length() > t.length()) {
            return false;
        }

        int i = 0;
        int j = 0;
        int sLen = s.length();
        int tLen = t.length();

        while (i < sLen && j < tLen) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        return i == sLen;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 392: Is Subsequence...");
        p392 solver = new p392();

        // Test 1: s = "abc", t = "ahbgdc" -> true
        assert solver.isSubsequence("abc", "ahbgdc") : "Expected true for 'abc' in 'ahbgdc'";
        System.out.println("Test 1: 'abc' in 'ahbgdc' -> true (Passed)");

        // Test 2: s = "axc", t = "ahbgdc" -> false
        assert !solver.isSubsequence("axc", "ahbgdc") : "Expected false for 'axc' in 'ahbgdc'";
        System.out.println("Test 2: 'axc' in 'ahbgdc' -> false (Passed)");

        // Test 3: Empty s -> true
        assert solver.isSubsequence("", "ahbgdc") : "Expected true for empty s";
        assert solver.isSubsequence("", "") : "Expected true for both empty";
        System.out.println("Test 3: Empty s -> true (Passed)");

        // Test 4: Order matters ("acb", "ahbgdc" -> false)
        assert !solver.isSubsequence("acb", "ahbgdc") : "Expected false when order is reversed";
        System.out.println("Test 4: Out-of-order 'acb' -> false (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
