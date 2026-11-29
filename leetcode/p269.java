package leetcode;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 269: Alien Dictionary
 * https://leetcode.com/problems/alien-dictionary/
 *
 * Given a sorted dictionary of an alien language, derive the lexicographical order of characters.
 * If the order is invalid or contains a cycle, return "".
 */
public class p269 {

    /**
     * Directed Graph Construction + Kahn's Algorithm (BFS Topological Sort)
     *
     * Time Complexity: O(C) where C is the total number of characters across all words.
     * Space Complexity: O(U + E) <= O(26 + 26^2) = O(1) auxiliary space.
     */
    public String alienOrder(String[] words) {
        if (words == null || words.length == 0) {
            return "";
        }

        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> inDegree = new HashMap<>();

        // Initialize all unique characters with an in-degree of 0
        for (String word : words) {
            for (char c : word.toCharArray()) {
                adj.putIfAbsent(c, new HashSet<>());
                inDegree.putIfAbsent(c, 0);
            }
        }

        // Compare adjacent pairs of words to build directed dependency edges
        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];

            // Invalid prefix check: "abc" before "ab" is illegal
            if (w1.length() > w2.length() && w1.startsWith(w2)) {
                return "";
            }

            int minLen = Math.min(w1.length(), w2.length());
            for (int j = 0; j < minLen; j++) {
                char c1 = w1.charAt(j);
                char c2 = w2.charAt(j);

                if (c1 != c2) {
                    // Directed edge c1 -> c2 represents c1 must appear before c2
                    if (adj.get(c1).add(c2)) {
                        inDegree.put(c2, inDegree.get(c2) + 1);
                    }
                    break; // First differing character defines the ordering between w1 and w2
                }
            }
        }

        // BFS Topological Sort (Kahn's Algorithm)
        Queue<Character> queue = new ArrayDeque<>();
        for (Map.Entry<Character, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.offer(entry.getKey());
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!queue.isEmpty()) {
            char curr = queue.poll();
            sb.append(curr);

            for (char next : adj.get(curr)) {
                inDegree.put(next, inDegree.get(next) - 1);
                if (inDegree.get(next) == 0) {
                    queue.offer(next);
                }
            }
        }

        // Cycle check: If topological order does not include all unique characters
        if (sb.length() < inDegree.size()) {
            return "";
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 269: Alien Dictionary...");
        p269 solver = new p269();

        // Test 1: ["wrt","wrf","er","ett","rftt"] -> "wertf"
        String[] words1 = {"wrt", "wrf", "er", "ett", "rftt"};
        String res1 = solver.alienOrder(words1);
        assert res1.equals("wertf") : "Expected 'wertf', got " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: ["z","x"] -> "zx"
        String[] words2 = {"z", "x"};
        String res2 = solver.alienOrder(words2);
        assert res2.equals("zx") : "Expected 'zx', got " + res2;
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: ["z","x","z"] -> "" (cycle: z -> x -> z)
        String[] words3 = {"z", "x", "z"};
        String res3 = solver.alienOrder(words3);
        assert res3.isEmpty() : "Expected '', got " + res3;
        System.out.println("Test 3: Cycle detected -> '' (Passed)");

        // Test 4: ["abc","ab"] -> "" (invalid prefix ordering)
        String[] words4 = {"abc", "ab"};
        String res4 = solver.alienOrder(words4);
        assert res4.isEmpty() : "Expected '', got " + res4;
        System.out.println("Test 4: Invalid prefix -> '' (Passed)");

        // Test 5: Single word ["z"] -> "z"
        String[] words5 = {"z"};
        assert solver.alienOrder(words5).equals("z") : "Expected 'z'";
        System.out.println("Test 5: Single word -> 'z' (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
