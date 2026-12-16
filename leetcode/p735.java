package leetcode;

import java.util.Arrays;

/**
 * LeetCode 735: Asteroid Collision
 * https://leetcode.com/problems/asteroid-collision/
 *
 * We are given an array asteroids of integers representing asteroids in a row.
 * Positive values move right; negative values move left.
 * Find out the state of the asteroids after all collisions.
 */
public class p735 {

    /**
     * Array-Backed Stack Collision Simulation.
     *
     * Collisions only occur when a right-moving asteroid on the stack (top > 0)
     * meets an incoming left-moving asteroid (ast < 0).
     *
     * Time Complexity: O(n) - Each asteroid is pushed and popped at most once.
     * Space Complexity: O(n) for the stack array.
     */
    public int[] asteroidCollision(int[] asteroids) {
        if (asteroids == null || asteroids.length <= 1) {
            return asteroids == null ? new int[0] : asteroids;
        }

        int[] stack = new int[asteroids.length];
        int top = 0;

        for (int ast : asteroids) {
            boolean destroyed = false;

            while (!destroyed && top > 0 && stack[top - 1] > 0 && ast < 0) {
                if (stack[top - 1] < -ast) {
                    top--; // Stack asteroid explodes; incoming continues
                } else if (stack[top - 1] == -ast) {
                    top--; // Both explode
                    destroyed = true;
                } else {
                    destroyed = true; // Incoming asteroid explodes
                }
            }

            if (!destroyed) {
                stack[top++] = ast;
            }
        }

        return Arrays.copyOf(stack, top);
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 735: Asteroid Collision...");
        p735 solver = new p735();

        // Test 1: [5, 10, -5] -> [5, 10]
        int[] res1 = solver.asteroidCollision(new int[]{5, 10, -5});
        assert Arrays.equals(res1, new int[]{5, 10}) : "Test 1 failed";
        System.out.println("Test 1: [5, 10, -5] -> " + Arrays.toString(res1) + " (Passed)");

        // Test 2: [8, -8] -> []
        int[] res2 = solver.asteroidCollision(new int[]{8, -8});
        assert Arrays.equals(res2, new int[]{}) : "Test 2 failed";
        System.out.println("Test 2: [8, -8] -> " + Arrays.toString(res2) + " (Passed)");

        // Test 3: [10, 2, -5] -> [10]
        int[] res3 = solver.asteroidCollision(new int[]{10, 2, -5});
        assert Arrays.equals(res3, new int[]{10}) : "Test 3 failed";
        System.out.println("Test 3: [10, 2, -5] -> " + Arrays.toString(res3) + " (Passed)");

        // Test 4: [-2, -1, 1, 2] -> [-2, -1, 1, 2] (no collision when diverging)
        int[] res4 = solver.asteroidCollision(new int[]{-2, -1, 1, 2});
        assert Arrays.equals(res4, new int[]{-2, -1, 1, 2}) : "Test 4 failed";
        System.out.println("Test 4: [-2, -1, 1, 2] -> " + Arrays.toString(res4) + " (Passed)");

        // Test 5: Chain destruction [1, 2, 3, -10] -> [-10]
        int[] res5 = solver.asteroidCollision(new int[]{1, 2, 3, -10});
        assert Arrays.equals(res5, new int[]{-10}) : "Test 5 failed";
        System.out.println("Test 5: Chain destruction -> " + Arrays.toString(res5) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
