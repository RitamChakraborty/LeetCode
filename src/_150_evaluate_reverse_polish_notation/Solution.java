package _150_evaluate_reverse_polish_notation;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stack: If encountered an operator, poll the last two perform the operation and push back. Be aware of the integer
 * overflow
 * Time: O(N)
 * Space: O(N)
 */
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Long> stack = new ArrayDeque<>();

        for (String token : tokens) {
            long a, b;

            switch (token) {
                case "+":
                    a = stack.poll();
                    b = stack.poll();
                    stack.push(b + a);
                    break;
                case "-":
                    a = stack.poll();
                    b = stack.poll();
                    stack.push(b - a);
                    break;
                case "*":
                    a = stack.poll();
                    b = stack.poll();
                    stack.push(b * a);
                    break;
                case "/":
                    a = stack.poll();
                    b = stack.poll();
                    stack.push(b / a);
                    break;
                default:
                    stack.push(Long.parseLong(token));
            }
        }

        return Math.toIntExact(stack.poll());
    }
}