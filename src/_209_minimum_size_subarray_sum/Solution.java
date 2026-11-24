package _209_minimum_size_subarray_sum;

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            nums[i] = sum;
        }

        int i = -1;
        int j = 0;

        while (i < j && j < nums.length) {
            int currentSum = nums[j] - (i == -1 ? 0 : nums[i]);

            if (currentSum >= target) {
                min = Integer.min(min, j - i);
                i++;
            } else {
                j++;
            }
        }

        return min == Integer.MAX_VALUE ? 0 : min;
    }
}

/**
 * Prefix Sum & Sliding Window: If the prefix sum is greater than target, keep sliding the left window while it's not
 * Time: O(N)
 * Space: O(1)
 */
class Solution1 {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0;
        int min = Integer.MAX_VALUE;
        int j = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            while (sum >= target) {
                min = Integer.min(min, i - j + 1);
                sum -= nums[j];
                j++;
            }
        }

        return min == Integer.MAX_VALUE ? 0 : min;
    }
}
