package leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 658: Find K Closest Elements
 * https://leetcode.com/problems/find-k-closest-elements/
 *
 * Given a sorted integer array arr, two integers k and x, return the k closest
 * integers to x in the array. The result should also be sorted in ascending order.
 */
public class p658 {

    /**
     * Binary Search for the Optimal Left Window Boundary.
     *
     * Searches over starting index [0, n - k]. Compares signed distance offsets
     * (x - arr[mid]) vs (arr[mid + k] - x) to shift the window toward x while
     * breaking ties in favor of the smaller element arr[mid].
     *
     * Time Complexity: O(log(n - k) + k)
     * Space Complexity: O(1) auxiliary space (excluding returned list)
     */
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - k;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (x - arr[mid] > arr[mid + k] - x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        List<Integer> result = new ArrayList<>(k);
        for (int i = left; i < left + k; i++) {
            result.add(arr[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 658: Find K Closest Elements...");
        p658 solver = new p658();

        // Test 1: arr = [1,2,3,4,5], k = 4, x = 3 -> [1,2,3,4]
        List<Integer> res1 = solver.findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, 3);
        assert res1.equals(List.of(1, 2, 3, 4)) : "Expected [1,2,3,4], got " + res1;
        System.out.println("Test 1: [1,2,3,4,5], k=4, x=3 -> " + res1 + " (Passed)");

        // Test 2: arr = [1,2,3,4,5], k = 4, x = -1 -> [1,2,3,4]
        List<Integer> res2 = solver.findClosestElements(new int[]{1, 2, 3, 4, 5}, 4, -1);
        assert res2.equals(List.of(1, 2, 3, 4)) : "Expected [1,2,3,4], got " + res2;
        System.out.println("Test 2: x < arr[0] -> " + res2 + " (Passed)");

        // Test 3: arr = [1,1,1,10,10,10], k = 1, x = 9 -> [10]
        List<Integer> res3 = solver.findClosestElements(new int[]{1, 1, 1, 10, 10, 10}, 1, 9);
        assert res3.equals(List.of(10)) : "Expected [10], got " + res3;
        System.out.println("Test 3: Duplicates -> " + res3 + " (Passed)");

        // Test 4: x > arr[n-1] -> last k elements
        List<Integer> res4 = solver.findClosestElements(new int[]{1, 2, 3, 4, 5}, 2, 100);
        assert res4.equals(List.of(4, 5)) : "Expected [4, 5], got " + res4;
        System.out.println("Test 4: x > arr[n-1] -> " + res4 + " (Passed)");

        System.out.println("All test cases passed successfully!");
    }
}
