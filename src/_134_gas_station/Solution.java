package _134_gas_station;

/**
 * Greedy: Total gas is always less than total cost. If the total diff is less than 0 be greedy about the index
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int tank = 0;
        int index = 0;

        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;

            if (tank < 0) {
                tank = 0;
                index = i + 1;
            }
        }

        return total >= 0 ? index : -1;
    }
}
