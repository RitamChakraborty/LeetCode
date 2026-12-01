package _4_median_of_two_sorted_arrays;

/**
 * Brute force; Merge two sorted array
 */
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int t = m + n;

        int[] nums = new int[t];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < m && j < n) {
            if (nums1[i] < nums2[j]) {
                nums[k++] = nums1[i++];
            } else {
                nums[k++] = nums2[j++];
            }
        }

        while (i < m) {
            nums[k++] = nums1[i++];
        }

        while (j < n) {
            nums[k++] = nums2[j++];
        }

        int mid = t / 2;

        if ((t & 1) == 0) {
            return (double) (nums[mid - 1] + nums[mid]) / 2;
        }

        return nums[mid];
    }
}