package _240_search_a_2d_matrix_ii;

import java.util.Arrays;

/**
 *
 */
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int[] rows : matrix) {
            if (rows[0] > target) break;
            if (rows[matrix[0].length - 1] >= target && Arrays.binarySearch(rows, target) >= 0) return true;
        }

        return false;
    }
}

class Solution1 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int l = 0;
        int h = n - 1; // 4

        while (l <= h) {
            int mid = l + (h - l) / 2; // 2
            if (matrix[mid][0] <= target || matrix[mid][m - 1] >= target) break;
            else if (matrix[mid][0] < target) h = mid + 1;
            else if (matrix[mid][0] > target) l = mid - 1;
        }

        while (l <= h) {
            if (Arrays.binarySearch(matrix[l], target) >= 0) return true;
            l++;
        }

        return false;
    }
}

/**
 * Binary Search: Narrow down the search by increasing rows and decreasing column
 * Time: O(M+N)
 * Space: O(1)
 */
class Solution2 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int n = matrix.length;
        int m = matrix[0].length;
        int col = m - 1;

        while (row < n && col >= 0) {
            if (matrix[row][col] == target) return true;
            else if (matrix[row][col] < target) row++;
            else col--;
        }

        return false;
    }
}