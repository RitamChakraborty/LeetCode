package _227_basic_calculator_ii;

import java.util.ArrayList;
import java.util.List;

/**
 * String: Treat negative as addition of positive. For multiplication and division keep track of the last operant
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    private static int getTotal(List<Integer> numbers, List<Character> symbols) {
        int total = numbers.getFirst();
        int last = numbers.getFirst();

        for (int i = 0; i < symbols.size(); i++) {
            char symbol = symbols.get(i);
            int right = numbers.get(i + 1);

            switch (symbol) {
                case '+':
                    total += right;
                    last = right;
                    break;
                case '-':
                    total += right * -1;
                    last = right * -1;
                    break;
                case '*':
                    total -= last;
                    last *= right;
                    total += last;
                    break;
                case '/':
                    total -= last;
                    last /= right;
                    total += last;
                    break;
            }
        }
        return total;
    }

    public int calculate(String s) {
        List<Integer> numbers = new ArrayList<>();
        List<Character> symbols = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue;
            } else if (Character.isDigit(ch)) {
                sb.append(ch);
            } else {
                numbers.add(Integer.parseInt(sb.toString()));
                symbols.add(ch);
                sb = new StringBuilder();
            }
        }

        numbers.add(Integer.parseInt(sb.toString()));

        return getTotal(numbers, symbols);
    }
}