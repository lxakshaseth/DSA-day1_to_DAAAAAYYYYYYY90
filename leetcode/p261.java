package leetcode;

/**
 * LeetCode 261: Graph Valid Tree
 * https://leetcode.com/problems/graph-valid-tree/
 *
 * Given n nodes labeled from 0 to n - 1 and a list of undirected edges,
 * determine if these edges make up a valid tree.
 */
public class p261 {

    public static class DSU {
        private final int[] parent;
        private final int[] rank;
        private int components;

        public DSU(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            this.components = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]); // Path compression
        }

        public boolean union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);

            // Cycle detected: both nodes already belong to the same component
            if (rootI == rootJ) {
                return false;
            }

            // Union by rank
            if (rank[rootI] < rank[rootJ]) {
                parent[rootI] = rootJ;
            } else if (rank[rootI] > rank[rootJ]) {
                parent[rootJ] = rootI;
            } else {
                parent[rootJ] = rootI;
                rank[rootI]++;
            }

            components--;
            return true;
        }

        public int getComponents() {
            return components;
        }
    }

    /**
     * Disjoint Set Union (Union-Find) with Path Compression and Union by Rank.
     *
     * A graph with n vertices is a valid tree iff:
     * 1. It has exactly n - 1 edges.
     * 2. It contains no cycles (union succeeds for all edges).
     * 3. It is fully connected (1 connected component).
     *
     * Time Complexity: O(n * alpha(n)) ≈ O(n)
     * Space Complexity: O(n) auxiliary space
     */
    public boolean validTree(int n, int[][] edges) {
        // Necessary tree property: exactly n - 1 edges
        if (edges.length != n - 1) {
            return false;
        }

        DSU dsu = new DSU(n);
        for (int[] edge : edges) {
            if (!dsu.union(edge[0], edge[1])) {
                return false; // Cycle detected
            }
        }

        return dsu.getComponents() == 1;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 261: Graph Valid Tree...");
        p261 solver = new p261();

        // Test 1: n = 5, edges = [[0,1],[0,2],[0,3],[1,4]] -> true
        int[][] edges1 = {{0, 1}, {0, 2}, {0, 3}, {1, 4}};
        boolean res1 = solver.validTree(5, edges1);
        assert res1 : "Expected true for star/tree graph";
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]] -> false (cycle 1-2-3-1)
        int[][] edges2 = {{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}};
        boolean res2 = solver.validTree(5, edges2);
        assert !res2 : "Expected false for cyclic graph";
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: Disconnected components with n - 1 edges
        // n = 4, edges = [[0,1],[2,3]] -> false (edges.length != 3)
        int[][] edges3 = {{0, 1}, {2, 3}};
        assert !solver.validTree(4, edges3) : "Expected false for disconnected components";
        System.out.println("Test 3: Disconnected components -> false (Passed)");

        // Test 4: Single node with 0 edges -> true
        int[][] edges4 = {};
        assert solver.validTree(1, edges4) : "Expected true for single node";
        System.out.println("Test 4: Single isolated node -> true (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
