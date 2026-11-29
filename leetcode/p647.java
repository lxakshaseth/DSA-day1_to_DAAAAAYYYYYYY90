package leetcode;

/**
 * LeetCode 647: Palindromic Substrings
 * https://leetcode.com/problems/palindromic-substrings/
 *
 * Given a string s, return the number of palindromic substrings in it.
 */
public class p647 {

    /**
     * Expand Around Center (Two Pointers).
     *
     * There are 2n - 1 possible centers:
     * - n odd-length centers: (i, i)
     * - n - 1 even-length centers: (i, i + 1)
     *
     * Time Complexity: O(n^2) worst case, O(n) best case
     * Space Complexity: O(1) auxiliary space
     */
    public int countSubstrings(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int totalCount = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            // Count odd-length palindromes centered at i
            totalCount += countPalindromesAroundCenter(s, i, i);
            // Count even-length palindromes centered between i and i + 1
            totalCount += countPalindromesAroundCenter(s, i, i + 1);
        }

        return totalCount;
    }

    private int countPalindromesAroundCenter(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 647: Palindromic Substrings...");
        p647 solver = new p647();

        // Test 1: "abc" -> 3 ("a", "b", "c")
        String s1 = "abc";
        int res1 = solver.countSubstrings(s1);
        assert res1 == 3 : "Expected 3, got " + res1;
        System.out.println("Test 1: 'abc' -> " + res1 + " (Passed)");

        // Test 2: "aaa" -> 6 ("a", "a", "a", "aa", "aa", "aaa")
        String s2 = "aaa";
        int res2 = solver.countSubstrings(s2);
        assert res2 == 6 : "Expected 6, got " + res2;
        System.out.println("Test 2: 'aaa' -> " + res2 + " (Passed)");

        // Test 3: Single character "z" -> 1
        String s3 = "z";
        int res3 = solver.countSubstrings(s3);
        assert res3 == 1 : "Expected 1, got " + res3;
        System.out.println("Test 3: 'z' -> " + res3 + " (Passed)");

        // Test 4: Palindrome with even & odd "abba" -> 6 ("a", "b", "b", "a", "bb", "abba")
        String s4 = "abba";
        int res4 = solver.countSubstrings(s4);
        assert res4 == 6 : "Expected 6, got " + res4;
        System.out.println("Test 4: 'abba' -> " + res4 + " (Passed)");

        // Test 5: "fdsklf" -> 6
        String s5 = "fdsklf";
        int res5 = solver.countSubstrings(s5);
        assert res5 == 6 : "Expected 6, got " + res5;
        System.out.println("Test 5: 'fdsklf' -> " + res5 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
