package leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 399: Evaluate Division
 * https://leetcode.com/problems/evaluate-division/
 *
 * You are given an array of variable pairs equations and an array of real numbers values,
 * where equations[i] = [Ai, Bi] and values[i] represent Ai / Bi = values[i].
 * Given queries[j] = [Cj, Dj], return the answers to all queries, or -1.0 if undetermined.
 */
public class p399 {

    /**
     * Weighted Directed Graph + DFS Path Product Evaluation.
     *
     * Models each equation A / B = val as bidirectional weighted edges:
     * A -> B (weight = val) and B -> A (weight = 1.0 / val).
     * Each query finds a path from C to D and multiplies edge weights along it.
     *
     * Time Complexity: O(E + Q * (V + E)) where E = equations, Q = queries
     * Space Complexity: O(V + E) for the adjacency map and recursion stack
     */
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();

        for (int i = 0; i < equations.size(); i++) {
            String u = equations.get(i).get(0);
            String v = equations.get(i).get(1);
            double val = values[i];

            graph.computeIfAbsent(u, k -> new HashMap<>()).put(v, val);
            graph.computeIfAbsent(v, k -> new HashMap<>()).put(u, 1.0 / val);
        }

        double[] results = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);

            if (!graph.containsKey(src) || !graph.containsKey(dst)) {
                results[i] = -1.0;
            } else if (src.equals(dst)) {
                results[i] = 1.0;
            } else {
                results[i] = dfs(src, dst, 1.0, graph, new HashSet<>());
            }
        }

        return results;
    }

    private double dfs(String curr, String target, double accProduct,
                       Map<String, Map<String, Double>> graph, Set<String> visited) {
        if (curr.equals(target)) {
            return accProduct;
        }

        visited.add(curr);
        Map<String, Double> neighbors = graph.get(curr);
        if (neighbors != null) {
            for (Map.Entry<String, Double> edge : neighbors.entrySet()) {
                String next = edge.getKey();
                if (!visited.contains(next)) {
                    double res = dfs(next, target, accProduct * edge.getValue(), graph, visited);
                    if (res != -1.0) {
                        return res;
                    }
                }
            }
        }

        return -1.0;
    }

    private static boolean approxEquals(double[] actual, double[] expected) {
        if (actual.length != expected.length) {
            return false;
        }
        for (int i = 0; i < actual.length; i++) {
            if (Math.abs(actual[i] - expected[i]) > 1e-5) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 399: Evaluate Division...");
        p399 solver = new p399();

        // Test 1: a/b = 2.0, b/c = 3.0
        List<List<String>> eq1 = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("b", "c"));
        double[] val1 = {2.0, 3.0};
        List<List<String>> q1 = Arrays.asList(
            Arrays.asList("a", "c"),
            Arrays.asList("b", "a"),
            Arrays.asList("a", "e"),
            Arrays.asList("a", "a"),
            Arrays.asList("x", "x")
        );
        double[] res1 = solver.calcEquation(eq1, val1, q1);
        double[] exp1 = {6.0, 0.5, -1.0, 1.0, -1.0};
        assert approxEquals(res1, exp1) : "Test 1 mismatch: " + Arrays.toString(res1);
        System.out.println("Test 1: " + Arrays.toString(res1) + " (Passed)");

        // Test 2: Disconnected components a/b = 0.5, c/d = 2.0, query a/d -> -1.0
        List<List<String>> eq2 = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("c", "d"));
        double[] val2 = {0.5, 2.0};
        List<List<String>> q2 = Arrays.asList(
            Arrays.asList("a", "d"),
            Arrays.asList("d", "c"),
            Arrays.asList("b", "a")
        );
        double[] res2 = solver.calcEquation(eq2, val2, q2);
        double[] exp2 = {-1.0, 0.5, 2.0};
        assert approxEquals(res2, exp2) : "Test 2 mismatch: " + Arrays.toString(res2);
        System.out.println("Test 2: Disconnected components -> " + Arrays.toString(res2) + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
