package leetcode;

/**
 * LeetCode 227: Basic Calculator II
 * https://leetcode.com/problems/basic-calculator-ii/
 *
 * Given a string s which represents an expression, evaluate this expression and return its value.
 * Integer division should truncate toward zero.
 */
public class p227 {

    /**
     * Single-Pass Stack-Free Operator Precedence Evaluation.
     *
     * Tracks a deferred term `lastNumber` so higher-precedence operators (* and /)
     * apply directly to `lastNumber`, while + and - commit `lastNumber` into `result`.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(1) auxiliary space
     */
    public int calculate(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int n = s.length();
        int result = 0;
        int lastNumber = 0;
        int currentNumber = 0;
        char lastOperator = '+';

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                currentNumber = currentNumber * 10 + (c - '0');
            }

            if ((!Character.isDigit(c) && c != ' ') || i == n - 1) {
                if (lastOperator == '+') {
                    result += lastNumber;
                    lastNumber = currentNumber;
                } else if (lastOperator == '-') {
                    result += lastNumber;
                    lastNumber = -currentNumber;
                } else if (lastOperator == '*') {
                    lastNumber *= currentNumber;
                } else if (lastOperator == '/') {
                    lastNumber /= currentNumber;
                }

                lastOperator = c;
                currentNumber = 0;
            }
        }

        return result + lastNumber;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 227: Basic Calculator II...");
        p227 solver = new p227();

        // Test 1: "3+2*2" -> 7
        assert solver.calculate("3+2*2") == 7 : "Expected 7";
        System.out.println("Test 1: '3+2*2' -> 7 (Passed)");

        // Test 2: " 3/2 " -> 1
        assert solver.calculate(" 3/2 ") == 1 : "Expected 1";
        System.out.println("Test 2: ' 3/2 ' -> 1 (Passed)");

        // Test 3: " 3+5 / 2 " -> 5
        assert solver.calculate(" 3+5 / 2 ") == 5 : "Expected 5";
        System.out.println("Test 3: ' 3+5 / 2 ' -> 5 (Passed)");

        // Test 4: Chained operations and trailing whitespace "14-3/2 " -> 13
        assert solver.calculate("14-3/2 ") == 13 : "Expected 13";
        System.out.println("Test 4: '14-3/2 ' -> 13 (Passed)");

        // Test 5: Multiplication & division precedence "2*3*4 - 10/2 + 1" -> 20
        assert solver.calculate("2*3*4 - 10/2 + 1") == 20 : "Expected 20";
        System.out.println("Test 5: '2*3*4 - 10/2 + 1' -> 20 (Passed)");

        // Test 6: Single integer with spaces "   42   " -> 42
        assert solver.calculate("   42   ") == 42 : "Expected 42";
        System.out.println("Test 6: '   42   ' -> 42 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
