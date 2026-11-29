package leetcode;

/**
 * LeetCode 567: Permutation in String
 * https://leetcode.com/problems/permutation-in-string/
 *
 * Given two strings s1 and s2, return true if s2 contains a permutation of s1, or false otherwise.
 */
public class p567 {

    /**
     * Fixed-Size Sliding Window with 26-Letter Matches Counter.
     *
     * Window size is fixed at s1.length(). Instead of comparing full frequency arrays
     * at each step (O(26)), we maintain the exact count of matching character frequencies
     * in O(1) time per window slide.
     *
     * Time Complexity: O(n2) where n2 = s2.length()
     * Space Complexity: O(1) auxiliary space (26-element arrays)
     */
    public boolean checkInclusion(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() > s2.length()) {
            return false;
        }

        int n1 = s1.length();
        int n2 = s2.length();

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];

        // Initialize counts for the first window of size n1
        for (int i = 0; i < n1; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            s2Count[s2.charAt(i) - 'a']++;
        }

        // Count how many character frequencies match initially
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == s2Count[i]) {
                matches++;
            }
        }

        // Slide the window across s2
        for (int i = 0; i < n2 - n1; i++) {
            if (matches == 26) {
                return true;
            }

            // Incoming character at the right end of the window
            int inChar = s2.charAt(i + n1) - 'a';
            s2Count[inChar]++;
            if (s2Count[inChar] == s1Count[inChar]) {
                matches++;
            } else if (s2Count[inChar] == s1Count[inChar] + 1) {
                matches--;
            }

            // Outgoing character at the left end of the window
            int outChar = s2.charAt(i) - 'a';
            s2Count[outChar]--;
            if (s2Count[outChar] == s1Count[outChar]) {
                matches++;
            } else if (s2Count[outChar] == s1Count[outChar] - 1) {
                matches--;
            }
        }

        return matches == 26;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 567: Permutation in String...");
        p567 solver = new p567();

        // Test 1: s1 = "ab", s2 = "eidbaooo" -> true ("ba")
        assert solver.checkInclusion("ab", "eidbaooo") : "Expected true for 'eidbaooo'";
        System.out.println("Test 1: 'ab' in 'eidbaooo' -> true (Passed)");

        // Test 2: s1 = "ab", s2 = "eidboaoo" -> false
        assert !solver.checkInclusion("ab", "eidboaoo") : "Expected false for 'eidboaoo'";
        System.out.println("Test 2: 'ab' in 'eidboaoo' -> false (Passed)");

        // Test 3: Exact match s1 = "adc", s2 = "dcda" -> true
        assert solver.checkInclusion("adc", "dcda") : "Expected true for 'dcda'";
        System.out.println("Test 3: 'adc' in 'dcda' -> true (Passed)");

        // Test 4: s1 longer than s2
        assert !solver.checkInclusion("hello", "o") : "Expected false when s1 is longer";
        System.out.println("Test 4: s1 longer than s2 -> false (Passed)");

        // Test 5: Single character match
        assert solver.checkInclusion("a", "a") : "Expected true for single character match";
        assert !solver.checkInclusion("a", "b") : "Expected false for single character mismatch";
        System.out.println("Test 5: Single characters (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
