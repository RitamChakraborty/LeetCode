package _93_restore_ip_addresses;

import java.util.*;

/**
 * Backtracking: Count the dots
 * Time:
 */
class Solution {
    private void backtrack(int index, int dots, String s, ArrayDeque<String> stack, List<String> result) {
        if (dots == 4 || index == s.length()) {
            if (dots == 4 && index == s.length()) {
                StringJoiner sj = new StringJoiner(".");
                Iterator<String> it = stack.descendingIterator();
                while (it.hasNext()) sj.add(it.next());
                result.add(sj.toString());
            }
            return;
        }

        int num = s.charAt(index) - '0';
        int i = 1;

        while (num < 256 && i < 4 ) {
            stack.push(String.valueOf(num));
            backtrack(index + i, dots + 1, s, stack, result);
            stack.pop();
            if (num == 0 || (index + i) == s.length()) break;
            int ch = s.charAt(index + i) - '0';
            num *= 10;
            num += ch;
            i++;
        }
    }

    public List<String> restoreIpAddresses(String s) {
        int n = s.length();
        List<String> result = new ArrayList<>();
        if (n < 4 || n > 12) return result;
        backtrack(0, 0, s, new ArrayDeque<String>(), result);
        return result;
    }
}
