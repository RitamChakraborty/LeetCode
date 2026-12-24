package _1296_divide_array_in_sets_of_k_consecutive_numbers;

import java.util.TreeMap;

/**
 * Hashing & Sorting: In a TreeMap remove the element if the count reaches 0
 * Time: O(NlogN)
 * Space: O(N)
 */
class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) return false;

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i : nums) {
            map.merge(i, 1, Integer::sum);
        }

        for (int i = 0; i < nums.length / k; i++) {
            int start = map.firstKey();
            int end = start + k;

            while (start < end) {
                if (!map.containsKey(start)) return false;
                int count = map.get(start);
                if (count == 1) map.remove(start);
                else map.put(start, count - 1);
                start++;
            }
        }

        return true;
    }
}
