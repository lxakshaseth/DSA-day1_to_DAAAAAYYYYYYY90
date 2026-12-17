package leetcode;

/**
 * LeetCode 151: Reverse Words in a String
 * https://leetcode.com/problems/reverse-words-in-a-string/
 *
 * Given an input string s, reverse the order of the words.
 * Normalizes leading, trailing, and multiple spaces between words to a single space.
 */
public class p151 {

    /**
     * Reverse Two-Pointer Scanning into StringBuilder (Zero Regex / Split Overhead).
     *
     * Scans from right to left, skipping whitespace runs and appending each identified
     * word slice directly into a StringBuilder.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(n) for the output StringBuilder
     */
    public String reverseWords(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder(s.length());
        int i = s.length() - 1;

        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }

            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(s, i + 1, end + 1);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 151: Reverse Words in a String...");
        p151 solver = new p151();

        // Test 1: "the sky is blue" -> "blue is sky the"
        String res1 = solver.reverseWords("the sky is blue");
        assert res1.equals("blue is sky the") : "Expected 'blue is sky the', got '" + res1 + "'";
        System.out.println("Test 1: '" + res1 + "' (Passed)");

        // Test 2: Leading & trailing spaces "  hello world  " -> "world hello"
        String res2 = solver.reverseWords("  hello world  ");
        assert res2.equals("world hello") : "Expected 'world hello', got '" + res2 + "'";
        System.out.println("Test 2: '" + res2 + "' (Passed)");

        // Test 3: Multiple spaces between words "a good   example" -> "example good a"
        String res3 = solver.reverseWords("a good   example");
        assert res3.equals("example good a") : "Expected 'example good a', got '" + res3 + "'";
        System.out.println("Test 3: '" + res3 + "' (Passed)");

        // Test 4: Single word & whitespace only
        assert solver.reverseWords("  single  ").equals("single") : "Single word failed";
        assert solver.reverseWords("     ").isEmpty() : "Whitespace-only failed";
        System.out.println("Test 4: Single word & whitespace-only (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
