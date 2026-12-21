package _322_coin_change;

import java.util.Arrays;

/**
 * 1D DP: Memorize the solutions of deducted amounts
 * Time: O(N*A)
 * Space: O(A)
 */
class Solution {
    private int coinChange(int[] coins, int amount, int[] mem) {
        if (amount == 0) return 0;
        if (amount < 0) return -1;
        if (mem[amount] != -2) return mem[amount];

        int minCount = Integer.MAX_VALUE;

        for (int coin : coins) {
            int sub = coinChange(coins, amount - coin, mem);

            if (sub >= 0) {
                minCount = Integer.min(minCount, sub + 1);
            }
        }

        mem[amount] = (minCount == Integer.MAX_VALUE) ? -1 : minCount;
        return mem[amount];
    }

    public int coinChange(int[] coins, int amount) {
        int[] mem = new int[amount + 1];
        Arrays.fill(mem, -2);
        return coinChange(coins, amount, mem);
    }
}
