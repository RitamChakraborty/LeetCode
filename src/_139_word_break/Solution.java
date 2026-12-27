package _139_word_break;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 1D DP: If a substring is qualified memorize and check for the rest of the substring and memorize it
 * Time: O(N^2)
 * Space: O(N)
 */
class Solution {
    boolean wordBreak(String s, Set<String> set, int index, int[] mem) {
        if (index == s.length()) return true;
        if (mem[index] != -1) return mem[index] == 1;
        StringBuilder sb = new StringBuilder();
        mem[index] = 0;

        for (int i = index; i < s.length(); i++) {
            sb.append(s.charAt(i));
            if (set.contains(sb.toString()) && wordBreak(s, set, i + 1, mem)) {
                mem[index] = 1;
                return true;
            }
        }

        return false;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        int[] mem = new int[s.length()];
        Arrays.fill(mem, -1);
        return wordBreak(s, set, 0, mem);
    }
}
