package _329_longest_increasing_path_in_a_matrix;

class Solution {
    private int longestIncreasingPath(int i, int j, int m, int n, int prev, int[][] matrix, boolean[][] visited) {
        if (i < 0 || i == n) return 0;
        if (j < 0 || j == m) return 0;
        if (visited[i][j]) return 0;
        if (matrix[i][j] <= prev) return 0;
        visited[i][j] = true;
        int current = matrix[i][j];

        int top =       longestIncreasingPath(i - 1, j, m, n, current, matrix, visited);
        int right =     longestIncreasingPath(i, j + 1, m, n, current, matrix, visited);
        int bottom =    longestIncreasingPath(i + 1, j, m, n, current, matrix, visited);
        int left =      longestIncreasingPath(i, j - 1, m, n, current, matrix, visited);

        visited[i][j] = false;
        return 1 + Integer.max(top, Integer.max(right, Integer.max(bottom, left)));
    }

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix[0].length;
        int n = matrix.length;
        boolean[][] visited = new boolean[n][m];
        int max = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int current = longestIncreasingPath(i, j, m, n, -1, matrix, visited);
                max = Integer.max(max, current);
            }
        }

        return max;
    }
}

/**
 * 2D DP: Memorize maximum path for every cell
 * Time: O(N^2)
 * Space: O(N^2)
 */
class SolutionOptimized {
    private int longestIncreasingPath(int i, int j, int m, int n, int prev, int[][] matrix, int[][] mem) {
        if (i < 0 || i == n) return 0;
        if (j < 0 || j == m) return 0;
        if (matrix[i][j] <= prev) return 0;
        if (mem[i][j] != 0) return mem[i][j];

        int current = matrix[i][j];

        int top = longestIncreasingPath(i - 1, j, m, n, current, matrix, mem);
        int right = longestIncreasingPath(i, j + 1, m, n, current, matrix, mem);
        int bottom = longestIncreasingPath(i + 1, j, m, n, current, matrix, mem);
        int left = longestIncreasingPath(i, j - 1, m, n, current, matrix, mem);


        int max = 1 + Integer.max(top, Integer.max(right, Integer.max(bottom, left)));
        mem[i][j] = max;

        return max;
    }

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix[0].length;
        int n = matrix.length;
        int[][] mem = new int[n][m];
        int max = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int current = longestIncreasingPath(i, j, m, n, -1, matrix, mem);
                mem[i][j] = current;
                max = Integer.max(max, current);
            }
        }

        return max;
    }
}
