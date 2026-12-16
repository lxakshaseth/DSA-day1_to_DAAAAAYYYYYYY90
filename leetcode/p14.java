package leetcode;

/**
 * LeetCode 14: Longest Common Prefix
 * https://leetcode.com/problems/longest-common-prefix/
 *
 * Write a function to find the longest common prefix string amongst an array of strings.
 * If there is no common prefix, return an empty string "".
 */
public class p14 {

    /**
     * Vertical String Scanning.
     *
     * Compares characters column by column across all strings using strs[0] as reference.
     * Terminates immediately upon the first length boundary or character mismatch.
     *
     * Time Complexity: O(S) where S is the sum of all characters in all strings
     * Space Complexity: O(1) auxiliary space
     */
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String first = strs[0];
        for (int i = 0; i < first.length(); i++) {
            char c = first.charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (i == strs[j].length() || strs[j].charAt(i) != c) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 14: Longest Common Prefix...");
        p14 solver = new p14();

        // Test 1: ["flower","flow","flight"] -> "fl"
        String res1 = solver.longestCommonPrefix(new String[]{"flower", "flow", "flight"});
        assert res1.equals("fl") : "Expected 'fl', got " + res1;
        System.out.println("Test 1: ['flower','flow','flight'] -> '" + res1 + "' (Passed)");

        // Test 2: ["dog","racecar","car"] -> ""
        String res2 = solver.longestCommonPrefix(new String[]{"dog", "racecar", "car"});
        assert res2.isEmpty() : "Expected '', got " + res2;
        System.out.println("Test 2: ['dog','racecar','car'] -> '' (Passed)");

        // Test 3: Identical strings ["test","test","test"] -> "test"
        String res3 = solver.longestCommonPrefix(new String[]{"test", "test", "test"});
        assert res3.equals("test") : "Expected 'test', got " + res3;
        System.out.println("Test 3: Identical strings -> '" + res3 + "' (Passed)");

        // Test 4: Prefix shorter than first string ["ab", "a"] -> "a"
        String res4 = solver.longestCommonPrefix(new String[]{"ab", "a"});
        assert res4.equals("a") : "Expected 'a', got " + res4;
        System.out.println("Test 4: ['ab', 'a'] -> '" + res4 + "' (Passed)");

        // Test 5: Contains empty string ["a", ""] -> ""
        String res5 = solver.longestCommonPrefix(new String[]{"a", ""});
        assert res5.isEmpty() : "Expected ''";
        System.out.println("Test 5: Contains empty string -> '' (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
