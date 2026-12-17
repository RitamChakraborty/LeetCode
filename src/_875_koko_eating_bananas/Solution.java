package _875_koko_eating_bananas;

/**
 * Binary Search: Binary search through the range [1, max_pile] to land on a solution that satisfy the condition
 * Time: O(log(max(N))*N)
 * Space: O(1)
 */
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];
        for (int pile : piles) max = Integer.max(max, pile);

        if (h == piles.length) return max;

        int low = 1;
        int high = max;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hours = 0;

            for (int pile : piles) {
                hours += ((long) pile + mid - 1L) / mid;
            }

            if (hours <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}