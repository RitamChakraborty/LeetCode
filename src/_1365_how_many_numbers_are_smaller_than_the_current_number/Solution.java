package _1365_how_many_numbers_are_smaller_than_the_current_number;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] copy = new int[nums.length];
        System.arraycopy(nums, 0, copy, 0, nums.length);
        Map<Integer, Integer> map = new HashMap<>();
        Arrays.sort(copy);

        for (int i = 0; i < copy.length; i++) {
            if (!map.containsKey(copy[i])) {
                map.put(copy[i], i);
            }
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = map.get(nums[i]);
        }

        return nums;
    }
}

/**
 * Prefix Sum: Do a prefix sum of the frequency map
 * Time: O(N)
 * Space: O(1)
 */
class SolutionOptimized {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] freq = new int[101];

        for (int i : nums) {
            freq[i]++;
        }

        for (int i = 1; i < 101; i++) {
            freq[i] += freq[i - 1];
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] == 0 ? 0 : freq[nums[i] - 1];
        }

        return nums;
    }
}