package _54_spiral_matrix;

import java.util.ArrayList;
import java.util.List;

/**
 * Condition switch based on the current direction
 * Time: O(M x N)
 * Space: O(M x N)
 */
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        char d = 'r';
        int i = 0;
        int j = 0;
        int n = matrix.length;
        int m = matrix[0].length;
        List<Integer> result = new ArrayList<>();
        boolean[][] visited = new boolean[n][m];

        while (i >= 0 && i != n && j >= 0 && j != m && !visited[i][j]) {
            result.add(matrix[i][j]);
            visited[i][j] = true;

            switch (d) {
                case 'r': {
                    if (j == m - 1 || visited[i][j + 1]) {
                        d = 'd';
                        i++;
                    } else {
                        j++;
                    }
                    break;
                }
                case 'd': {
                    if (i == n - 1 || visited[i + 1][j]) {
                        d = 'l';
                        j--;
                    } else i++;
                    break;
                }
                case 'l': {
                    if (j == 0 || visited[i][j - 1]) {
                        d = 'u';
                        i--;
                    } else j--;
                    break;
                }
                case 'u': {
                    if (visited[i - 1][j]) {
                        d = 'r';
                        j++;
                    } else i--;
                    break;
                }
                default:
            }
        }

        return result;
    }
}
