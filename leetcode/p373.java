package leetcode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * LeetCode 373: Find K Pairs with Smallest Sums
 * https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
 *
 * You are given two integer arrays nums1 and nums2 sorted in non-decreasing order
 * and an integer k. Return the k pairs (u1, v1), ..., (uk, vk) with the smallest sums.
 */
public class p373 {

    /**
     * Min-Heap Multi-Way Sorted Merge.
     *
     * Seeds the min-heap with (i, 0) for i in [0 .. min(n1, k) - 1].
     * Each extracted pair (i, j) pushes its next column successor (i, j + 1),
     * avoiding duplicate visits without needing a visited set.
     *
     * Time Complexity: O(k * log(min(n1, k)))
     * Space Complexity: O(min(n1, k)) auxiliary space for the heap
     */
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums1 == null || nums2 == null || nums1.length == 0 || nums2.length == 0 || k <= 0) {
            return result;
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            Comparator.comparingLong(pair -> (long) nums1[pair[0]] + nums2[pair[1]])
        );

        int seedLimit = Math.min(nums1.length, k);
        for (int i = 0; i < seedLimit; i++) {
            minHeap.offer(new int[]{i, 0});
        }

        while (k > 0 && !minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int i = curr[0];
            int j = curr[1];

            result.add(List.of(nums1[i], nums2[j]));
            k--;

            if (j + 1 < nums2.length) {
                minHeap.offer(new int[]{i, j + 1});
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 373: Find K Pairs with Smallest Sums...");
        p373 solver = new p373();

        // Test 1: nums1 = [1,7,11], nums2 = [2,4,6], k = 3 -> [[1,2],[1,4],[1,6]]
        List<List<Integer>> res1 = solver.kSmallestPairs(new int[]{1, 7, 11}, new int[]{2, 4, 6}, 3);
        assert res1.equals(List.of(List.of(1, 2), List.of(1, 4), List.of(1, 6)))
            : "Test 1 failed: " + res1;
        System.out.println("Test 1: " + res1 + " (Passed)");

        // Test 2: nums1 = [1,1,2], nums2 = [1,2,3], k = 2 -> [[1,1],[1,1]]
        List<List<Integer>> res2 = solver.kSmallestPairs(new int[]{1, 1, 2}, new int[]{1, 2, 3}, 2);
        assert res2.equals(List.of(List.of(1, 1), List.of(1, 1)))
            : "Test 2 failed: " + res2;
        System.out.println("Test 2: " + res2 + " (Passed)");

        // Test 3: k larger than total possible pairs (k = 10, n1*n2 = 4)
        List<List<Integer>> res3 = solver.kSmallestPairs(new int[]{1, 2}, new int[]{3, 4}, 10);
        assert res3.size() == 4 : "Expected 4 pairs, got " + res3.size();
        assert res3.get(0).equals(List.of(1, 3)) && res3.get(3).equals(List.of(2, 4))
            : "Expected first [1, 3] and last [2, 4], got " + res3;
        assert res3.containsAll(List.of(List.of(1, 4), List.of(2, 3)))
            : "Expected middle tie pairs [1, 4] and [2, 3], got " + res3;
        System.out.println("Test 3: k > total pairs -> " + res3 + " (Passed)");

        // Test 4: Negative integers [-10, -4, 0, 0, 6], [3, 5, 6, 7, 8, 100], k = 3
        List<List<Integer>> res4 = solver.kSmallestPairs(
            new int[]{-10, -4, 0, 0, 6},
            new int[]{3, 5, 6, 7, 8, 100},
            3
        );
        assert res4.equals(List.of(List.of(-10, 3), List.of(-10, 5), List.of(-10, 6)))
            : "Test 4 failed: " + res4;
        System.out.println("Test 4: Negative integers -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
