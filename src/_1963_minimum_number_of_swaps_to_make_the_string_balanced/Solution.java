package _1963_minimum_number_of_swaps_to_make_the_string_balanced;

/**
 * Greedy: Keep a track of the unbalanced opening and closing. As one swap takes care of the two unbalanced return
 * equal division by 2
 * Example: <code>]]][[[ -> []][[] (swap 1) -> [[][]] (swap 2)</code>
 * Time: O(N)
 * Space: O(1);
 */
class Solution {
    public int minSwaps(String s) {
        int imbalance = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '[') {
                imbalance++;
            } else if (imbalance > 0) {
                imbalance--;
            }
        }

        return (imbalance + 1) / 2;
    }
}