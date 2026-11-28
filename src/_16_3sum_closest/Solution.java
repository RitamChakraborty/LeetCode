package _16_3sum_closest;

import java.util.Arrays;

/**
 * Sorting / Two Pointers / Greedy: We don't need to worry if the current sum is contributing to the solution or not. Because
 * we only care about the minimum difference. Rest of the solution is like 3sum.
 * Time: O(N^2)
 * Space: O(1)
 */
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int minDiff = Integer.MAX_VALUE;
        int answer = 0;

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                int absDiff = Math.abs(target - sum);

                if (absDiff < minDiff) {
                    minDiff = absDiff;
                    answer = sum;
                }

                if (sum == target) return sum;
                else if (sum > target) {
                    k--;
                    while (k > j && nums[k] == nums[k + 1]) k--;
                } else {
                    j++;
                    while (j < k && nums[j] == nums[j - 1]) j++;
                }
            }
        }

        return answer;
    }
}
