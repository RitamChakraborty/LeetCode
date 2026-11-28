package _167_two_sum_ii_input_array_is_sorted;

/**
 * Two Pointers & Sliding Window: Compare the current sum with the required sum. Increment the left and right pointers
 * accordingly
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left + 1, right + 1};
            else if (sum > target) right--;
            else left++;
        }

        return new int[2];
    }
}
