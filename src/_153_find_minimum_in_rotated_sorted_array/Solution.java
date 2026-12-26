package _153_find_minimum_in_rotated_sorted_array;

/**
 * Binary Search: If mid is greater than then right check between mid + 1 and right
 * Time: O(logN)
 * Space: O(1)
 */
class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }
}
