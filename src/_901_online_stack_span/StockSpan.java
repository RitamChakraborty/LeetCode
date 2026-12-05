package _901_online_stack_span;

import java.util.Stack;

/**
 * Monotonic Stack: Keep the only local maxima with its count
 * Time: O(N)
 * Space: O(N)
 */
class StockSpanner {
    static record Pair(int key, int value) {
    }

    private final Stack<Pair> stack = new Stack<>();

    public int next(int price) {
        if (stack.isEmpty()) {
            stack.push(new Pair(price, 1));
            return 1;
        } else {
            int count = 1;

            while (!stack.isEmpty() && stack.peek().key <= price) {
                Pair pair = stack.pop();
                count += pair.value;
            }

            stack.push(new Pair(price, count));
            return count;
        }
    }
}