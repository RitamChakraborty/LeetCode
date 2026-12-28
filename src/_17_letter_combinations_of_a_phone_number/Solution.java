package _17_letter_combinations_of_a_phone_number;

import java.util.*;

/**
 * Backtracking: For every digit backtrack the letter combinations
 * Time: O(4^NxN)
 * Space: O(N)
 */
class Solution {
    private void letterCombinations(int index, String digits, Map<Character, List<Character>> map, ArrayDeque<Character> stack, List<String> result) {
        if (index == digits.length()) {
            StringBuilder sb = new StringBuilder();
            for (char ch : stack) sb.append(ch);
            result.add(sb.reverse().toString());
            return;
        }

        for (char ch : map.get(digits.charAt(index))) {
            stack.push(ch);
            letterCombinations(index + 1, digits, map, stack, result);
            stack.pop();
        }
    }

    public List<String> letterCombinations(String digits) {
        Map<Character, List<Character>> map = new HashMap<>();
        map.put('2', List.of('a', 'b', 'c'));
        map.put('3', List.of('d', 'e', 'f'));
        map.put('4', List.of('g', 'h', 'i'));
        map.put('5', List.of('j', 'k', 'l'));
        map.put('6', List.of('m', 'n', 'o'));
        map.put('7', List.of('p', 'q', 'r', 's'));
        map.put('8', List.of('t', 'u', 'v'));
        map.put('9', List.of('w', 'x', 'y', 'z'));

        List<String> result = new ArrayList<>();
        letterCombinations(0, digits, map, new ArrayDeque<Character>(), result);
        return result;
    }
}
