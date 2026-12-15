package _162_find_peak_element;

/**
 * Binary Search: The peak is always higher than the peak element. So binary search according to that condition
 * Time: O(logN)
 * Space: O(1)
 */
class Solution {
    public int findPeakElement(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid > 0 && nums[mid] < nums[mid - 1]) {
                high = mid - 1;
            } else if (mid < nums.length - 1 && nums[mid] < nums[mid + 1]) {
                low = mid + 1;
            } else {
                return mid;
            }
        }

        return -1;
    }
}
