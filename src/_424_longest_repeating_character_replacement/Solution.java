package _424_longest_repeating_character_replacement;

/**
 * Hashing / Two Pointers / Sliding Window / Greedy: The length of the window minus the number of most frequent
 * character in that window must be less than equal to K. Update the max length if that true.
 * Time: O(N)
 * Space: O(1);
 *
 */
class Solution {
    public int characterReplacement(String s, int k) {
        int[] map = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            int charIdx = s.charAt(right) - 'A';
            map[charIdx]++;
            maxFreq = Integer.max(maxFreq, map[charIdx]);

            if (right - left + 1 - maxFreq > k) {
                map[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Integer.max(right - left + 1, maxLen);
        }

        return maxLen;
    }
}
