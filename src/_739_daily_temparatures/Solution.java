package _739_daily_temparatures;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Monotonic Stack: Keep popping the temparature which are less than the current
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int[] dailyTemperatures(int[] temps) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = temps.length;
        int[] result = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            int count = 1;

            while (!stack.isEmpty() && temps[stack.peek()] <= temps[i]) {
                count += result[stack.pop()];
            }

            if (stack.isEmpty()) count = 0;

            stack.push(i);
            result[i] = count;
        }

        return result;
    }
}
