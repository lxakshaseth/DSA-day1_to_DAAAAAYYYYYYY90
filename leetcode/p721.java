package leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 721: Accounts Merge
 * https://leetcode.com/problems/accounts-merge/
 *
 * Given a list of accounts where each element accounts[i] is a list of strings,
 * where the first element accounts[i][0] is a name, and the rest are emails.
 * Merge accounts belonging to the same person (sharing any email) and return each
 * account with its name followed by its emails in sorted order.
 */
public class p721 {

    public static class DSU {
        private final int[] parent;
        private final int[] rank;

        public DSU(int n) {
            this.parent = new int[n];
            this.rank = new int[n];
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

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI == rootJ) {
                return;
            }

            if (rank[rootI] < rank[rootJ]) {
                parent[rootI] = rootJ;
            } else if (rank[rootI] > rank[rootJ]) {
                parent[rootJ] = rootI;
            } else {
                parent[rootJ] = rootI;
                rank[rootI]++;
            }
        }
    }

    /**
     * Disjoint Set Union over Account Indices + Email Grouping.
     *
     * Time Complexity: O(N * alpha(A) + N log N) where N is total emails, A is accounts count
     * Space Complexity: O(N) auxiliary space
     */
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        if (accounts == null || accounts.isEmpty()) {
            return new ArrayList<>();
        }

        int n = accounts.size();
        DSU dsu = new DSU(n);
        Map<String, Integer> emailToAccount = new HashMap<>();

        // Step 1: Union accounts that share at least one email
        for (int i = 0; i < n; i++) {
            List<String> acc = accounts.get(i);
            for (int j = 1; j < acc.size(); j++) {
                String email = acc.get(j);
                Integer prevAccIdx = emailToAccount.get(email);
                if (prevAccIdx == null) {
                    emailToAccount.put(email, i);
                } else {
                    dsu.union(i, prevAccIdx);
                }
            }
        }

        // Step 2: Group all distinct emails under their representative root account index
        Map<Integer, List<String>> rootToEmails = new HashMap<>();
        for (Map.Entry<String, Integer> entry : emailToAccount.entrySet()) {
            String email = entry.getKey();
            int root = dsu.find(entry.getValue());
            rootToEmails.computeIfAbsent(root, k -> new ArrayList<>()).add(email);
        }

        // Step 3: Sort emails and format merged accounts
        List<List<String>> merged = new ArrayList<>();
        for (Map.Entry<Integer, List<String>> entry : rootToEmails.entrySet()) {
            int rootIdx = entry.getKey();
            List<String> emails = entry.getValue();
            Collections.sort(emails);

            List<String> account = new ArrayList<>(emails.size() + 1);
            account.add(accounts.get(rootIdx).get(0));
            account.addAll(emails);
            merged.add(account);
        }

        return merged;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 721: Accounts Merge...");
        p721 solver = new p721();

        // Test 1: Standard merge
        List<List<String>> accounts1 = Arrays.asList(
            Arrays.asList("John", "johnsmith@mail.com", "john_newyork@mail.com"),
            Arrays.asList("John", "johnsmith@mail.com", "john00@mail.com"),
            Arrays.asList("Mary", "mary@mail.com"),
            Arrays.asList("John", "johnnybravo@mail.com")
        );
        List<List<String>> res1 = solver.accountsMerge(accounts1);
        assert res1.size() == 3 : "Expected 3 merged accounts, got " + res1.size();

        boolean foundMergedJohn = false;
        for (List<String> acc : res1) {
            if (acc.get(0).equals("John") && acc.size() == 4) {
                assert acc.equals(Arrays.asList("John", "john00@mail.com", "john_newyork@mail.com", "johnsmith@mail.com"))
                    : "Unexpected sorted emails: " + acc;
                foundMergedJohn = true;
            }
        }
        assert foundMergedJohn : "Expected merged John account with 3 sorted emails";
        System.out.println("Test 1: Standard merge -> " + res1 + " (Passed)");

        // Test 2: Transitive chain merge (A shares with B, B shares with C)
        List<List<String>> accounts2 = Arrays.asList(
            Arrays.asList("David", "d0@m.co", "d1@m.co"),
            Arrays.asList("David", "d2@m.co", "d3@m.co"),
            Arrays.asList("David", "d1@m.co", "d2@m.co")
        );
        List<List<String>> res2 = solver.accountsMerge(accounts2);
        assert res2.size() == 1 : "Expected 1 unified account, got " + res2.size();
        assert res2.get(0).equals(Arrays.asList("David", "d0@m.co", "d1@m.co", "d2@m.co", "d3@m.co"))
            : "Transitive merge mismatch: " + res2;
        System.out.println("Test 2: Transitive chain merge -> " + res2 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
