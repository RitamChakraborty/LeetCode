package _846_hand_of_straights;

import java.util.TreeMap;

/**
 * Hashing & Sorting: In a TreeMap remove the element if the count reaches 0
 * Time: O(NlogN)
 * Space: O(N)
 */
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i : hand) {
            map.merge(i, 1, Integer::sum);
        }

        for (int i = 0; i < hand.length / groupSize; i++) {
            int start = map.firstKey();
            int end = start + groupSize;

            while (start < end) {
                if (!map.containsKey(start)) return false;
                int count = map.get(start);
                if (count == 1) map.remove(start);
                else map.put(start, count - 1);
                start++;
            }
        }

        return true;
    }
}
