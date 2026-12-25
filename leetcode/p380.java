package leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * LeetCode 380: Insert Delete GetRandom O(1)
 * https://leetcode.com/problems/insert-delete-getrandom-o1/
 *
 * Implement the RandomizedSet class with insert, remove, and getRandom
 * operations all running in average O(1) time complexity.
 */
public class p380 {

    /**
     * HashMap (Value -> Index) + Dynamic ArrayList Swap-With-Last Removal.
     *
     * Time Complexity: O(1) average for insert, remove, and getRandom
     * Space Complexity: O(n) for storing active elements
     */
    public static class RandomizedSet {
        private final List<Integer> values;
        private final Map<Integer, Integer> valToIndex;
        private final Random random;

        public RandomizedSet() {
            this.values = new ArrayList<>();
            this.valToIndex = new HashMap<>();
            this.random = new Random(42);
        }

        public boolean insert(int val) {
            if (valToIndex.containsKey(val)) {
                return false;
            }
            valToIndex.put(val, values.size());
            values.add(val);
            return true;
        }

        public boolean remove(int val) {
            Integer idx = valToIndex.get(val);
            if (idx == null) {
                return false;
            }

            int lastIdx = values.size() - 1;
            int lastVal = values.get(lastIdx);

            if (idx != lastIdx) {
                values.set(idx, lastVal);
                valToIndex.put(lastVal, idx);
            }

            values.remove(lastIdx);
            valToIndex.remove(val);
            return true;
        }

        public int getRandom() {
            return values.get(random.nextInt(values.size()));
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 380: Insert Delete GetRandom O(1)...");

        RandomizedSet set = new RandomizedSet();
        assert set.insert(1) : "Expected true inserting 1";
        assert !set.remove(2) : "Expected false removing absent 2";
        assert set.insert(2) : "Expected true inserting 2";
        int rand1 = set.getRandom();
        assert rand1 == 1 || rand1 == 2 : "Expected 1 or 2, got " + rand1;
        assert set.remove(1) : "Expected true removing 1";
        assert !set.insert(2) : "Expected false inserting duplicate 2";
        assert set.getRandom() == 2 : "Expected only remaining element 2";
        System.out.println("Test 1: Basic sequence -> passed!");

        // Test 2: Remove last element & re-insert
        assert set.remove(2) : "Expected true removing 2";
        assert !set.remove(2) : "Expected false removing empty";
        assert set.insert(10) : "Expected true inserting 10";
        assert set.insert(20) : "Expected true inserting 20";
        assert set.insert(30) : "Expected true inserting 30";
        assert set.remove(20) : "Expected true removing middle element 20";
        assert set.remove(30) : "Expected true removing swapped last element 30";
        assert set.getRandom() == 10 : "Expected 10";
        System.out.println("Test 2: Swap-with-last removal & re-insertion -> passed!");

        System.out.println("All test cases passed successfully!");
    }
}
