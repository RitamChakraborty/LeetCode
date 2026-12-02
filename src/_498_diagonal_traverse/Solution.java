package _498_diagonal_traverse;

/**
 * Matrix: Traverse the top row, then traverse the right most column
 * Time: O(M x N)
 * Space: O(1)
 */
class Solution {
    private int fillUpResult(int r, int c, int k, int[][] mat, int[] result, boolean flag) {
        int n = mat.length;
        int m = mat[0].length;
        int i = r;
        int j = c;

        if (flag) {
            while (i != n - 1 && j != 0) {
                i++;
                j--;
            }

            while (i >= 0 && j < m) {
                result[k++] = mat[i--][j++];
            }
        } else {
            while (i < n && j >= 0) {
                result[k++] = mat[i++][j--];
            }
        }

        return k;
    }

    public int[] findDiagonalOrder(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int[] result = new int[m * n];

        int c = 0;
        int r = 0;
        int k = 0;
        boolean flag = true;

        while (c < m) {
            k = fillUpResult(r, c, k, mat, result, flag);
            flag = !flag;
            c++;
        }

        c = m - 1;
        r = 1;

        while (r < n) {
            k = fillUpResult(r, c, k, mat, result, flag);
            flag = !flag;
            r++;
        }

        return result;
    }
}
