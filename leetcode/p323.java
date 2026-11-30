package leetcode;

/**
 * LeetCode 323: Number of Connected Components in an Undirected Graph
 * https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/
 *
 * Given n nodes labeled from 0 to n - 1 and a list of undirected edges,
 * return the number of connected components in the graph.
 */
public class p323 {

    public static class DSU {
        private final int[] parent;
        private final int[] rank;
        private int count;

        public DSU(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
            this.count = n;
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

            count--;
            return true;
        }

        public int getCount() {
            return count;
        }
    }

    /**
     * Disjoint Set Union (Union-Find) with Rank & Path Compression.
     *
     * Time Complexity: O(V + E * alpha(V)) ≈ O(V + E)
     * Space Complexity: O(V) auxiliary space
     */
    public int countComponents(int n, int[][] edges) {
        if (n <= 0) {
            return 0;
        }

        DSU dsu = new DSU(n);
        for (int[] edge : edges) {
            dsu.union(edge[0], edge[1]);
        }

        return dsu.getCount();
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 323: Number of Connected Components in an Undirected Graph...");
        p323 solver = new p323();

        // Test 1: n = 5, edges = [[0,1],[1,2],[3,4]] -> 2
        int[][] edges1 = {{0, 1}, {1, 2}, {3, 4}};
        int res1 = solver.countComponents(5, edges1);
        assert res1 == 2 : "Expected 2, got " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: n = 5, edges = [[0,1],[1,2],[2,3],[3,4]] -> 1 (all connected)
        int[][] edges2 = {{0, 1}, {1, 2}, {2, 3}, {3, 4}};
        int res2 = solver.countComponents(5, edges2);
        assert res2 == 1 : "Expected 1, got " + res2;
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: No edges, all isolated nodes: n = 4, edges = [] -> 4
        int[][] edges3 = {};
        int res3 = solver.countComponents(4, edges3);
        assert res3 == 4 : "Expected 4, got " + res3;
        System.out.println("Test 3: Isolated nodes -> " + res3 + " (Passed)");

        // Test 4: Fully connected with cycles: n = 3, edges = [[0,1],[1,2],[2,0]] -> 1
        int[][] edges4 = {{0, 1}, {1, 2}, {2, 0}};
        int res4 = solver.countComponents(3, edges4);
        assert res4 == 1 : "Expected 1, got " + res4;
        System.out.println("Test 4: Triangle cycle -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
