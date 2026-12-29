package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 71: Simplify Path
 * https://leetcode.com/problems/simplify-path/
 *
 * Given an absolute Unix-style path, convert it to its simplified canonical path.
 */
public class p71 {

    /**
     * Linear Segment Parsing with Deque Stack.
     *
     * Scans slash-delimited segments in one pass, ignoring "." and empty runs,
     * popping the top directory on "..", and pushing valid directory names onto an ArrayDeque.
     *
     * Time Complexity: O(n) single pass
     * Space Complexity: O(n) for directory stack and canonical output
     */
    public String simplifyPath(String path) {
        if (path == null || path.isEmpty()) {
            return "/";
        }

        Deque<String> stack = new ArrayDeque<>();
        int n = path.length();
        int i = 0;

        while (i < n) {
            while (i < n && path.charAt(i) == '/') {
                i++;
            }
            if (i == n) {
                break;
            }

            int start = i;
            while (i < n && path.charAt(i) != '/') {
                i++;
            }

            String segment = path.substring(start, i);
            if (segment.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pollLast();
                }
            } else if (!segment.equals(".")) {
                stack.addLast(segment);
            }
        }

        if (stack.isEmpty()) {
            return "/";
        }

        StringBuilder sb = new StringBuilder();
        for (String dir : stack) {
            sb.append('/').append(dir);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 71: Simplify Path...");
        p71 solver = new p71();

        // Test 1: "/home/" -> "/home"
        assert solver.simplifyPath("/home/").equals("/home") : "Test 1 failed";
        System.out.println("Test 1: '/home/' -> '/home' (Passed)");

        // Test 2: "/home//foo/" -> "/home/foo"
        assert solver.simplifyPath("/home//foo/").equals("/home/foo") : "Test 2 failed";
        System.out.println("Test 2: '/home//foo/' -> '/home/foo' (Passed)");

        // Test 3: "/home/user/Documents/../Pictures" -> "/home/user/Pictures"
        assert solver.simplifyPath("/home/user/Documents/../Pictures").equals("/home/user/Pictures") : "Test 3 failed";
        System.out.println("Test 3: Parent navigation -> '/home/user/Pictures' (Passed)");

        // Test 4: "/../" -> "/" (cannot go above root)
        assert solver.simplifyPath("/../").equals("/") : "Test 4 failed";
        System.out.println("Test 4: '/..//' -> '/' (Passed)");

        // Test 5: "/.../a/../b/c/../d/./" -> "/.../b/d" ("..." is a valid directory name)
        String res5 = solver.simplifyPath("/.../a/../b/c/../d/./");
        assert res5.equals("/.../b/d") : "Expected '/.../b/d', got " + res5;
        System.out.println("Test 5: Triple dots -> '" + res5 + "' (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
