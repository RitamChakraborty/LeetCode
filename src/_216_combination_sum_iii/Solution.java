package _216_combination_sum_iii;

import java.util.ArrayList;
import java.util.List;

/**
 * Backtracking: Increasing backtracking of 1 to 9
 * Time: O(K.P(K.9)
 * Space: O(1)
 */
class Solution {
    private void backtrack(int k, int n, int index, boolean[] visited, List<List<Integer>> result) {
        if (n < 0) return;
        if (k == 0) {
            if (n == 0) {
                List<Integer> list = new ArrayList<>();
                for (int i = 1; i < 10; i++) if (visited[i]) list.add(i);
                result.add(list);
            }

            return;
        }

        for (int i = index + 1; i <= 9; i++) {
            if (visited[i]) continue;
            visited[i] = true;
            backtrack(k - 1, n - i, i, visited, result);
            visited[i] = false;
        }
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] visited = new boolean[10];
        backtrack(k, n, 0, visited, result);
        return result;
    }
}