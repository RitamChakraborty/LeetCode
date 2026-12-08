package _1877_minimize_maxium_pair_sum_in_array;

import java.util.Arrays;

/**
 * Greedy: Take the pair with max difference
 * Time: O(NLogN)
 * Space: O(1) / O(N)
 */
class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int max = Integer.MIN_VALUE;
        int i = 0;
        int j = nums.length - 1;

        while (i < j) {
            max = Integer.max(max, nums[i] + nums[j]);
            i++;
            j--;
        }

        return max;
    }
}
