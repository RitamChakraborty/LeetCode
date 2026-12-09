package _904_fruits_into_basket;

import java.util.HashMap;
import java.util.Map;

/**
 * Sliding Window: Keep track of the previous 2 type of fruits into a map
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public int totalFruit(int[] fruits) {
        if (fruits.length < 3) return fruits.length;
        Map<Integer, Integer> basket = new HashMap<>();
        int max = 0;
        int left = 0;

        for (int right = 0; right < fruits.length; right++) {
            basket.put(fruits[right], basket.getOrDefault(fruits[right], 0) + 1);

            while (basket.size() > 2) {
                basket.put(fruits[left], basket.get(fruits[left]) - 1);
                if (basket.get(fruits[left]) == 0) {
                    basket.remove(fruits[left]);
                }
                left++;
            }

            max = Integer.max(max, right - left + 1);
        }

        return max;
    }
}
