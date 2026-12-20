package _1011_capacity_to_ship_packages_within_d_days;

/**
 * Binary Search: Search for the minimum weight
 * Time: O(Nlog(sum(weights) - max(weights))
 * Space: O(1)
 */
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;

        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canShipInDays(weights, days, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    private boolean canShipInDays(int[] weights, int days, int capacity) {
        int currentDays = 1;
        int currentWeight = 0;

        for (int weight : weights) {
            if (currentWeight + weight > capacity) {
                currentDays++;
                currentWeight = 0;
            }
            currentWeight += weight;
        }

        return currentDays <= days;
    }
}