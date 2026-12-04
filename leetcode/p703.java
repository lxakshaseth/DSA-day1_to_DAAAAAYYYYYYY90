package leetcode;

import java.util.PriorityQueue;

/**
 * LeetCode 703: Kth Largest Element in a Stream
 * https://leetcode.com/problems/kth-largest-element-in-a-stream/
 *
 * Design a class to find the kth largest element in a stream.
 * Note that it is the kth largest element in the sorted order, not the kth distinct element.
 */
public class p703 {

    /**
     * Min-Heap capped at size k.
     *
     * Constructor Time Complexity: O(n log k)
     * add() Time Complexity: O(log k)
     * Space Complexity: O(k)
     */
    public static class KthLargest {
        private final int k;
        private final PriorityQueue<Integer> minHeap;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            this.minHeap = new PriorityQueue<>(k);
            if (nums != null) {
                for (int num : nums) {
                    add(num);
                }
            }
        }

        public int add(int val) {
            if (minHeap.size() < k) {
                minHeap.offer(val);
            } else if (val > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(val);
            }
            return minHeap.peek();
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 703: Kth Largest Element in a Stream...");

        // Test 1: k = 3, nums = [4, 5, 8, 2]
        KthLargest kth1 = new KthLargest(3, new int[]{4, 5, 8, 2});
        assert kth1.add(3) == 4 : "Expected 4";
        assert kth1.add(5) == 5 : "Expected 5";
        assert kth1.add(10) == 5 : "Expected 5";
        assert kth1.add(9) == 8 : "Expected 8";
        assert kth1.add(4) == 8 : "Expected 8";
        System.out.println("Test 1: [4, 5, 8, 2] stream updates -> [4, 5, 5, 8, 8] (Passed)");

        // Test 2: Empty initial array, k = 1
        KthLargest kth2 = new KthLargest(1, new int[]{});
        assert kth2.add(-3) == -3 : "Expected -3";
        assert kth2.add(-2) == -2 : "Expected -2";
        assert kth2.add(-4) == -2 : "Expected -2";
        assert kth2.add(0) == 0 : "Expected 0";
        assert kth2.add(4) == 4 : "Expected 4";
        System.out.println("Test 2: Empty initial stream with k = 1 (Passed)");

        // Test 3: Initial array size smaller than k (k = 4, nums = [7, 7, 7])
        KthLargest kth3 = new KthLargest(4, new int[]{7, 7, 7});
        assert kth3.add(7) == 7 : "Expected 7";
        assert kth3.add(8) == 7 : "Expected 7";
        assert kth3.add(9) == 7 : "Expected 7";
        assert kth3.add(10) == 7 : "Expected 7";
        assert kth3.add(11) == 8 : "Expected 8";
        System.out.println("Test 3: Duplicate elements and delayed full heap (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
