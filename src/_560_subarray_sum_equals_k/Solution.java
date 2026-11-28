package _560_subarray_sum_equals_k;

import java.util.HashMap;
import java.util.Map;

/**
 * Prefix Sum & Hashing: Keep a hash of sumSoFar with their count. If needed sum is found in the hash, add it with the
 * result. Initialize the hashmap keeping mind of the fact that first element can also be equal to K.
 * Time: O(N)
 * Space: O(N)
 */
class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int count = 0;
        map.put(0, 1);

        for (int num : nums) {
            sum += num;
            int prefixNeeded = sum - k;
            count += map.getOrDefault(prefixNeeded, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}