package leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 846: Hand of Straights
 * https://leetcode.com/problems/hand-of-straights/
 *
 * Alice has some number of cards and she wants to rearrange the cards into groups
 * so that each group is of size groupSize, and consists of groupSize consecutive cards.
 * Return true if she can rearrange the cards, or false otherwise.
 */
public class p846 {

    /**
     * Optimal O(n) HashMap Chain-Start Greedy Reduction.
     *
     * For any unconsumed card, walk backward to find the start of its consecutive chain.
     * Moving forward through the chain, any remaining count of the smallest unconsumed value
     * must initiate that many consecutive groups of length groupSize.
     *
     * Time Complexity: O(n) - Each card enters and leaves the map in amortized O(1) total steps.
     * Space Complexity: O(n) - Frequency HashMap.
     */
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand == null || hand.length % groupSize != 0) {
            return false;
        }
        if (groupSize == 1) {
            return true;
        }

        Map<Integer, Integer> count = new HashMap<>();
        for (int card : hand) {
            count.put(card, count.getOrDefault(card, 0) + 1);
        }

        for (int card : hand) {
            if (count.getOrDefault(card, 0) == 0) {
                continue;
            }

            // Walk backward to the earliest unconsumed card in this consecutive sequence
            int start = card;
            while (start > Integer.MIN_VALUE && count.getOrDefault(start - 1, 0) > 0) {
                start--;
            }

            // Greedily resolve groups from start up to card
            for (int curr = start; curr <= card; curr++) {
                int need = count.getOrDefault(curr, 0);
                if (need == 0) {
                    continue;
                }

                for (int offset = 0; offset < groupSize; offset++) {
                    int nextCard = curr + offset;
                    int available = count.getOrDefault(nextCard, 0);
                    if (available < need) {
                        return false;
                    }
                    count.put(nextCard, available - need);
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 846: Hand of Straights...");
        p846 solver = new p846();

        // Test 1: [1,2,3,6,2,3,4,7,8], groupSize = 3 -> true ([1,2,3],[2,3,4],[6,7,8])
        int[] hand1 = {1, 2, 3, 6, 2, 3, 4, 7, 8};
        assert solver.isNStraightHand(hand1, 3) : "Expected true for Test 1";
        System.out.println("Test 1: [1,2,3,6,2,3,4,7,8], groupSize = 3 -> true (Passed)");

        // Test 2: [1,2,3,4,5], groupSize = 4 -> false
        int[] hand2 = {1, 2, 3, 4, 5};
        assert !solver.isNStraightHand(hand2, 4) : "Expected false for Test 2";
        System.out.println("Test 2: [1,2,3,4,5], groupSize = 4 -> false (Passed)");

        // Test 3: Overlapping duplicate groups [1,1,2,2,3,3], groupSize = 3 -> true
        int[] hand3 = {1, 1, 2, 2, 3, 3};
        assert solver.isNStraightHand(hand3, 3) : "Expected true for duplicate groups";
        System.out.println("Test 3: [1,1,2,2,3,3], groupSize = 3 -> true (Passed)");

        // Test 4: Gap breaking consecutive run [1,2,4,5], groupSize = 3 -> false (4 % 3 != 0)
        // Even with divisible length [1,2,3,5,6,7], groupSize = 2 -> false
        int[] hand4 = {1, 2, 3, 5, 6, 7};
        assert !solver.isNStraightHand(hand4, 2) : "Expected false when gap leaves isolated cards";
        System.out.println("Test 4: [1,2,3,5,6,7], groupSize = 2 -> false (Passed)");

        // Test 5: groupSize = 1 -> always true
        int[] hand5 = {8, 10, 12};
        assert solver.isNStraightHand(hand5, 1) : "Expected true for groupSize = 1";
        System.out.println("Test 5: groupSize = 1 -> true (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
