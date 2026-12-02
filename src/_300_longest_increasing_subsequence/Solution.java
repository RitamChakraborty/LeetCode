package _300_longest_increasing_subsequence;

/**
 * DP: Going right to left memoize the previous iterations
 * Time: O(N^2)
 * Space: O(N)
 */
class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int maxLen = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            int num = nums[i];
            int j = i + 1;
            int max = 0;

            while (j < nums.length) {
                if (nums[j] > num) {
                    max = Integer.max(max, dp[j]);
                }
                j++;
            }

            int currentMax = 1 + max;
            dp[i] = currentMax;
            maxLen = Integer.max(maxLen, currentMax);
        }

        return maxLen;
    }
}