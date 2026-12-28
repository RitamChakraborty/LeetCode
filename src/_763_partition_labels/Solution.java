package _763_partition_labels;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Greedy: Merge intervals
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    static class Pair {
        int i, j;

        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public List<Integer> partitionLabels(String s) {
        Map<Character, Pair> map = new LinkedHashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                map.get(ch).j = i;
            } else {
                map.put(ch, new Pair(i, i));
            }
        }

        int min = -1;
        int max = -1;

        for (Pair pair : map.values()) {
            if (min == -1 && max == -1) {
                min = pair.i;
                max = pair.j;
            } else if (pair.i > max) {
                result.add(max - min + 1);
                min = pair.i;
                max = pair.j;
            } else if (pair.i < max) {
                max = Integer.max(max, pair.j);
            }
        }

        result.add(max - min + 1);

        return result;
    }
}
