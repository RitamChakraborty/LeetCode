package _705_design_hashset;

import java.util.ArrayList;
import java.util.List;

/**
 * Hashing: Prime number as array size and keep the collisions in the list
 * Time: O(N/B)
 * Space: O(B)
 */
public class MyHashSet {
    int bucketSize = 1009;
    List<Integer>[] buckets;

    @SuppressWarnings("unchecked")
    public MyHashSet() {
        buckets = new List[bucketSize];
    }

    private int getHash(int key) {
        return key % bucketSize;
    }

    public void add(int key) {
        int hash = getHash(key);
        if (buckets[hash] == null) buckets[hash] = new ArrayList<>();
        if (!buckets[hash].contains(key)) buckets[hash].add(key);
    }

    public void remove(int key) {
        int hash = getHash(key);
        if (buckets[hash] == null) return;
        buckets[hash].remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        int hash = getHash(key);
        if (buckets[hash] == null) return false;
        return buckets[hash].contains(key);
    }
}
