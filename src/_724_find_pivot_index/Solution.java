package _724_find_pivot_index;

/**
 * Prefix Sum: The sum of the right side will be the difference between the last index of the prefix sum and the current
 * index
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int pivotIndex(int[] nums) {
        int sumSoFar = 0;

        for (int i = 0; i < nums.length; i++) {
            sumSoFar += nums[i];
            nums[i] = sumSoFar;
        }

        for (int i = 0; i < nums.length; i++) {
            if ((i == 0 && nums[nums.length - 1] - nums[i] == 0) || (i != 0 && nums[i - 1] == nums[nums.length - 1] - nums[i]))
                return i;
        }

        return -1;
    }
}
