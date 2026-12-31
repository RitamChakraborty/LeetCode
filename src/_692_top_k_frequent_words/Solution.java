package _692_top_k_frequent_words;

import java.util.*;

/**
 * Hashing & Priority Queue: Create a frequency map and put it all in a priority queue
 * Time: O(N.LogN)
 * Space: O(N)
 */
class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String word : words) map.merge(word, 1, Integer::sum);
        PriorityQueue<Map.Entry<String, Integer>> queue = new PriorityQueue<>((a, b) -> {
            if (Objects.equals(a.getValue(), b.getValue())) return a.getKey().compareTo(b.getKey());
            return Integer.compare(b.getValue(), a.getValue());
        });
        queue.addAll(map.entrySet());
        List<String> list = new ArrayList<>(k);
        while (k != 0) {
            list.add(queue.poll().getKey());
            k--;
        };
        return list;
    }
}
