package _973_k_closest_points_to_origin;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Min Heap: Put the points to a mean heap and poll k elements
 * Time: O(NlogN)
 * Space: O(1)
 */
class Solution {
    private record Point(int x, int y) {
    }

    public int[][] kClosest(int[][] points, int k) {
        Queue<Point> queue = new PriorityQueue<Point>(Comparator.comparingDouble(p -> Math.sqrt(p.x * p.x + p.y * p.y)));

        for (int[] point : points) {
            queue.offer(new Point(point[0], point[1]));
        }

        int[][] result = new int[k][2];

        for (int i = 0; i < k; i++) {
            Point point = queue.poll();
            result[i][0] = point.x;
            result[i][1] = point.y;
        }

        return result;
    }
}
