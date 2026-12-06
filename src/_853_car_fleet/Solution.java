package _853_car_fleet;

import java.util.Comparator;
import java.util.Stack;

/**
 * Sorting & Monotonic Stack: Cars placed in sorted order based on the position are compared based on the time they
 * will reach their destination
 * Time: O(N * LogN)
 * Space: O(N)
 */
class Solution {
    private static record Car(int position, int speed) {
        double getTime(int target) {
            return ((double) (target - position)) / speed;
        }
    }

    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Car> stack = new Stack<>();
        int result = 0;

        for (int i = 0; i < position.length; i++) {
            stack.push(new Car(position[i], speed[i]));
        }

        stack.sort(Comparator.comparingInt(a -> a.position));

        while (!stack.isEmpty()) {
            Car current = stack.pop();
            double currentTime = current.getTime(target);
            result++;

            while (!stack.isEmpty()) {
                Car top = stack.peek();
                double topTime = top.getTime(target);

                if (topTime <= currentTime) {
                    stack.pop();
                } else {
                    break;
                }
            }
        }

        return result;
    }
}