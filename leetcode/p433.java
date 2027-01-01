package leetcode;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 433: Minimum Genetic Mutation
 * https://leetcode.com/problems/minimum-genetic-mutation/
 *
 * Given two 8-character gene strings startGene and endGene (from 'A', 'C', 'G', 'T')
 * and a gene bank, return the minimum number of single-character mutations needed to
 * transform startGene into endGene, or -1 if impossible.
 */
public class p433 {

    private static final char[] BASES = {'A', 'C', 'G', 'T'};

    /**
     * Breadth-First Search (BFS) Shortest Mutation Path.
     *
     * Time Complexity: O(B * L * 4) where B = bank.length and L = 8
     * Space Complexity: O(B) for bank set, visited set, and queue
     */
    public int minMutation(String startGene, String endGene, String[] bank) {
        if (startGene.equals(endGene)) {
            return 0;
        }

        Set<String> validBank = new HashSet<>(Arrays.asList(bank));
        if (!validBank.contains(endGene)) {
            return -1;
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.offer(startGene);
        visited.add(startGene);

        int mutations = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            mutations++;

            for (int k = 0; k < size; k++) {
                char[] chars = queue.poll().toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];
                    for (char base : BASES) {
                        if (base == original) {
                            continue;
                        }

                        chars[i] = base;
                        String nextGene = new String(chars);

                        if (nextGene.equals(endGene)) {
                            return mutations;
                        }

                        if (validBank.contains(nextGene) && visited.add(nextGene)) {
                            queue.offer(nextGene);
                        }
                    }
                    chars[i] = original;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 433: Minimum Genetic Mutation...");
        p433 solver = new p433();

        // Test 1: 1 mutation
        int res1 = solver.minMutation("AACCGGTT", "AACCGGTA", new String[]{"AACCGGTA"});
        assert res1 == 1 : "Expected 1, got " + res1;
        System.out.println("Test 1: 1 mutation -> " + res1 + " (Passed)");

        // Test 2: 2 mutations
        int res2 = solver.minMutation("AACCGGTT", "AAACGGTA", new String[]{"AACCGGTA", "AACCGCTA", "AAACGGTA"});
        assert res2 == 2 : "Expected 2, got " + res2;
        System.out.println("Test 2: 2 mutations -> " + res2 + " (Passed)");

        // Test 3: End gene missing from bank -> -1
        int res3 = solver.minMutation("AAAAACCC", "AACCCCCC", new String[]{"AAAACCCC", "AAACCCCC"});
        assert res3 == -1 : "Expected -1, got " + res3;
        System.out.println("Test 3: End missing from bank -> " + res3 + " (Passed)");

        // Test 4: Already equal -> 0
        assert solver.minMutation("AACCGGTT", "AACCGGTT", new String[]{}) == 0 : "Expected 0";
        System.out.println("Test 4: Identical start/end -> 0 (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
