package _79_word_search;

/**
 * Backtracking: For every i and j do a dsf
 * Time: O(M.N.3^L)
 * Space: O(M.N + L)
 */
class Solution {
    private boolean exist(int i, int j, int index, char[][] board, boolean[][] visited, String word) {
        if (i < 0 || i == board.length) return false;
        if (j < 0 || j == board[i].length) return false;
        if (visited[i][j]) return false;
        if (board[i][j] != word.charAt(index)) return false;
        if (index == word.length() - 1) return true;

        visited[i][j] = true;

        boolean top = exist(i - 1, j, index + 1, board, visited, word);
        boolean right = exist(i, j + 1, index + 1, board, visited, word);
        boolean bottom = exist(i + 1, j, index + 1, board, visited, word);
        boolean left = exist(i, j - 1, index + 1, board, visited, word);

        visited[i][j] = false;

        return top || right || bottom || left;
    }

    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        if (word.length() > rows * cols) return false;

        int[] freq = new int[128];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                freq[board[i][j]]++;
            }
        }

        for (char ch : word.toCharArray()) {
            freq[ch]--;
            if (freq[ch] < 0) return false;
        }

        boolean[][] visited = new boolean[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                boolean result = exist(i, j, 0, board, visited, word);
                if (result) return true;
            }
        }

        return false;
    }
}
