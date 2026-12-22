package _96_unique_binary_search_trees;

import java.util.Arrays;

/**
 * 1D DP: Given a number, compute the combination of left side and right side from memory
 * Time: O(N^2)
 * Space: O(N)
 */
class Solution {
    public int numTrees(int n, int[] mem) {
        if (n < 2) return 1;
        if (n == 2) return 2;
        if (mem[n] != -1) return mem[n];
        int count = 0;

        for (int i = 1; i <= n; i++) {
            int left = numTrees(i - 1);
            int right = numTrees(n - i);
            count += left * right;
        }

        mem[n] = count;
        return count;
    }

    public int numTrees(int n) {
        int[] mem = new int[n + 1];
        Arrays.fill(mem, -1);
        return numTrees(n, mem);
    }
}