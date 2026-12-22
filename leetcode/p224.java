package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 224: Basic Calculator
 * https://leetcode.com/problems/basic-calculator/
 *
 * Given a string s representing a valid expression with +, -, (, ), spaces, and integers
 * (including unary minus), implement a basic calculator to evaluate it.
 */
public class p224 {

    /**
     * Single-Pass Stack Evaluation (Context & Sign Saving on Parentheses).
     *
     * Accumulates the current parenthesis scope in `result` and `sign`.
     * Upon encountering '(', saves outer `result` and `sign` onto the stack and resets.
     * Upon encountering ')', closes the inner scope, applies the outer sign, and merges
     * back into the outer result.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(n) stack depth for nested parentheses
     */
    public int calculate(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int num = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                num = 0;
                result *= stack.pop(); // outer sign
                result += stack.pop(); // outer result
            }
        }

        return result + sign * num;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 224: Basic Calculator...");
        p224 solver = new p224();

        // Test 1: "1 + 1" -> 2
        assert solver.calculate("1 + 1") == 2 : "Expected 2";
        System.out.println("Test 1: '1 + 1' -> 2 (Passed)");

        // Test 2: " 2-1 + 2 " -> 3
        assert solver.calculate(" 2-1 + 2 ") == 3 : "Expected 3";
        System.out.println("Test 2: ' 2-1 + 2 ' -> 3 (Passed)");

        // Test 3: "(1+(4+5+2)-3)+(6+8)" -> 23
        assert solver.calculate("(1+(4+5+2)-3)+(6+8)") == 23 : "Expected 23";
        System.out.println("Test 3: '(1+(4+5+2)-3)+(6+8)' -> 23 (Passed)");

        // Test 4: Unary negation cases "-2 + 1" -> -1, "-(3 + 4)" -> -7, "1-(     -2)" -> 3
        assert solver.calculate("-2 + 1") == -1 : "Expected -1";
        assert solver.calculate("-(3 + 4)") == -7 : "Expected -7";
        assert solver.calculate("1-(     -2)") == 3 : "Expected 3";
        System.out.println("Test 4: Unary negation cases (Passed)");

        // Test 5: Large integer literal "2147483647" -> Integer.MAX_VALUE
        assert solver.calculate("2147483647") == Integer.MAX_VALUE : "Expected Integer.MAX_VALUE";
        System.out.println("Test 5: Single MAX_VALUE literal (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
