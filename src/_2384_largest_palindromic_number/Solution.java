package _2384_largest_palindromic_number;

/**
 * Greedy: Consider the higher number pairs first
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public String largestPalindromic(String num) {
        int[] map = new int[10];

        for (char ch : num.toCharArray()) {
            map[ch - '0']++;
        }

        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();

        for (int i = 9; i >= 0; i--) {
            if (i == 0 && s1.isEmpty()) continue;

            while (map[i] > 1) {
                s1.append(Integer.valueOf(i).toString());
                s2.append(Integer.valueOf(i).toString());
                map[i] -= 2;
            }
        }

        for (int i = 9; i >= 0; i--) {
            if (map[i] > 0) {
                s1.append(Integer.valueOf(i).toString());
                break;
            }
        }

        return s1.append(s2.reverse()).toString();
    }
}
