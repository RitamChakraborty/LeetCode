package _41_first_missing_positive;

/**
 * Utilize the same array to denote if an element exists or not. As we're only dealing with only positive numbers.
 * Any element < 1 or > N can be eliminated
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            nums[i] = Integer.max(nums[i], 0);
            if (nums[i] > n) nums[i] = 0;
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) continue;
            int index = Math.abs(nums[i]) - 1;
            if (index > n) continue;
            nums[index] = (nums[index] == 0 ? (int) 100_000 : Math.abs(nums[index])) * -1;
        }

        for (int i = 1; i <= n; i++) {
            if (nums[i - 1] >= 0) return i;
        }

        return n + 1;
    }
}
