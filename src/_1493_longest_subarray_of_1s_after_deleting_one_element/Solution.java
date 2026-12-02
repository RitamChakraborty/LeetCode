package _1493_longest_subarray_of_1s_after_deleting_one_element;

/**
 * Sliding Window: Left should be increased as long as zero count > 1
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0;
        int zeroCount = 0;
        int max = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) {
                zeroCount++;
            }

            while (zeroCount > 1) {
                if (nums[left] == 0) zeroCount--;
                left++;
            }

            max = Integer.max(max, right - left);
        }

        return max;
    }
}
