package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 232: Implement Queue using Stacks
 * https://leetcode.com/problems/implement-queue-using-stacks/
 *
 * Implement a first in first out (FIFO) queue using only two stacks.
 * Supports push, pop, peek, and empty in amortized O(1) time per operation.
 */
public class p232 {

    /**
     * Amortized O(1) Two-Stack Lazy Transfer Queue.
     *
     * `inStack` absorbs incoming pushes in O(1). `outStack` serves peeks and pops;
     * elements transfer from `inStack` to `outStack` only when `outStack` becomes empty.
     *
     * Time Complexity: O(1) amortized for all operations
     * Space Complexity: O(n) storing elements across the two stacks
     */
    public static class MyQueue {
        private final Deque<Integer> inStack;
        private final Deque<Integer> outStack;

        public MyQueue() {
            this.inStack = new ArrayDeque<>();
            this.outStack = new ArrayDeque<>();
        }

        public void push(int x) {
            inStack.push(x);
        }

        public int pop() {
            shiftIfNeeded();
            return outStack.pop();
        }

        public int peek() {
            shiftIfNeeded();
            return outStack.peek();
        }

        public boolean empty() {
            return inStack.isEmpty() && outStack.isEmpty();
        }

        private void shiftIfNeeded() {
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LeetCode 232: Implement Queue using Stacks...");

        MyQueue q = new MyQueue();
        assert q.empty() : "Newly created queue should be empty";

        q.push(1);
        q.push(2);
        assert q.peek() == 1 : "Expected front 1";
        assert q.pop() == 1 : "Expected popped 1";
        assert !q.empty() : "Queue should not be empty";

        // Interleaved push and pop across transfer
        q.push(3);
        q.push(4);
        assert q.pop() == 2 : "Expected popped 2";
        assert q.peek() == 3 : "Expected front 3";
        assert q.pop() == 3 : "Expected popped 3";
        assert q.pop() == 4 : "Expected popped 4";
        assert q.empty() : "Queue should be empty after draining all elements";

        System.out.println("All test cases passed successfully!");
    }
}
