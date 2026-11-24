package _523_continuous_subarray_sum;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int sumSoFar = 0;

        for (int i = 0; i < nums.length; i++) {
            sumSoFar += nums[i];
            nums[i] = sumSoFar;
        }

        for (int i = -1; i < nums.length - 2; i++) {
            for (int j = i + 2; j < nums.length; j++) {
                int sum = nums[j] - (i == -1 ? 0 : nums[i]);
                if (sum % k == 0) return true;
            }
        }

        return false;
    }
}

/**
 * Prefix Sum & Hashing: In the map keep the remainder and index. If same remainder is encountered again make sure the
 * index differs by 2
 * Time: O(N)
 * Space: O(N)
 */
class SolutionOptimized {
    public boolean checkSubarraySum(int[] nums, int k) {
        int sumSoFar = 0;
        Map<Integer, Integer> map = new HashMap<>();
        // The subarray must contain at least 2 elements, so the first element being divisible by k isn't the answer
        map.put(0, -1);

        for (int i = 0; i < nums.length; i++) {
            sumSoFar += nums[i];
            int rem = sumSoFar % k;

            if (map.containsKey(rem)) {
                if (i - map.get(rem) > 1) return true;
            } else {
                map.put(rem, i);
            }
        }

        return false;
    }
}