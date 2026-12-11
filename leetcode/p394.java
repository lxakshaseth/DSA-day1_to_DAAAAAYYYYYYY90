package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 394: Decode String
 * https://leetcode.com/problems/decode-string/
 *
 * Given an encoded string, return its decoded string.
 * The encoding rule is: k[encoded_string], where the encoded_string inside
 * the square brackets is repeated exactly k times. Supports nested brackets.
 */
public class p394 {

    /**
     * Two-Stack Iterative Nested Expression Decoder.
     *
     * Maintains separate stacks for pending repeat counts and parent StringBuilder contexts
     * upon encountering '[' and expands the inner substring upon encountering ']'.
     *
     * Time Complexity: O(L) where L is the length of the final decoded output string
     * Space Complexity: O(L) for the stacks and StringBuilders
     */
    public String decodeString(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> stringStack = new ArrayDeque<>();

        StringBuilder currentStr = new StringBuilder();
        int currentNum = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                currentNum = currentNum * 10 + (c - '0');
            } else if (c == '[') {
                countStack.push(currentNum);
                stringStack.push(currentStr);
                currentNum = 0;
                currentStr = new StringBuilder();
            } else if (c == ']') {
                int repeat = countStack.pop();
                StringBuilder parent = stringStack.pop();
                for (int r = 0; r < repeat; r++) {
                    parent.append(currentStr);
                }
                currentStr = parent;
            } else {
                currentStr.append(c);
            }
        }

        return currentStr.toString();
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 394: Decode String...");
        p394 solver = new p394();

        // Test 1: "3[a]2[bc]" -> "aaabcbc"
        String res1 = solver.decodeString("3[a]2[bc]");
        assert res1.equals("aaabcbc") : "Expected 'aaabcbc', got " + res1;
        System.out.println("Test 1: '3[a]2[bc]' -> " + res1 + " (Passed)");

        // Test 2: "3[a2[c]]" -> "accaccacc" (nested)
        String res2 = solver.decodeString("3[a2[c]]");
        assert res2.equals("accaccacc") : "Expected 'accaccacc', got " + res2;
        System.out.println("Test 2: '3[a2[c]]' -> " + res2 + " (Passed)");

        // Test 3: "2[abc]3[cd]ef" -> "abcabccdcdcdef" (trailing literal)
        String res3 = solver.decodeString("2[abc]3[cd]ef");
        assert res3.equals("abcabccdcdcdef") : "Expected 'abcabccdcdcdef', got " + res3;
        System.out.println("Test 3: '2[abc]3[cd]ef' -> " + res3 + " (Passed)");

        // Test 4: Multi-digit repeat "10[a]" -> "aaaaaaaaaa"
        String res4 = solver.decodeString("10[a]");
        assert res4.equals("aaaaaaaaaa") : "Expected 10 'a's, got " + res4;
        System.out.println("Test 4: '10[a]' -> " + res4 + " (Passed)");

        // Test 5: Plain string without brackets "abc" -> "abc"
        assert solver.decodeString("abc").equals("abc") : "Expected 'abc'";
        System.out.println("Test 5: Plain string 'abc' -> abc (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
