package _735_asteroid_collision;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stack: Keep popping the top
 * Time: O(N)
 * Space: O(N)
 */
class Solution {
    private boolean wouldCollide(int a, int b) {
        return a > 0 && b < 0;
    }

    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>(); // [-6]

        for (int i : asteroids) { // i:-6
            boolean isDestroyed = false;

            while (!isDestroyed && !stack.isEmpty() && wouldCollide(stack.peek(), i)) {
                int top = Math.abs(stack.peek());
                int current = Math.abs(i);

                if (top == current) { // Both are equal, both get destroyed
                    stack.pop();
                    isDestroyed = true;
                } else if (top < current) { // Top was weaker, top get destroyed
                    stack.pop();
                } else if (top > current) { // Current is weaker, get destroyed
                    isDestroyed = true;
                }
            }

            if (!isDestroyed) {
                stack.push(i);
            }
        }

        int[] result = new int[stack.size()];
        int i = stack.size();

        while (!stack.isEmpty()) {
            result[--i] = stack.pop();
        }

        return result;
    }
}