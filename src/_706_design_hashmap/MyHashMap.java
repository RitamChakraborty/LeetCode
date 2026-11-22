package _706_design_hashmap;

import java.util.ArrayList;
import java.util.List;

/**
 * Hashing: Prime number as array size and keep the collisions in the list
 * Time: O(N/B)
 * Space: O(B)
 */
public class MyHashMap {
    private final int bucketSize = 1009;
    List<Entry>[] buckets;

    private static class Entry {
        int key;
        int value;

        Entry(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        buckets = new List[bucketSize];
    }

    private int getHash(int key) {
        return key % bucketSize;
    }

    public void put(int key, int value) {
        int hash = getHash(key);

        if (buckets[hash] == null) {
            buckets[hash] = new ArrayList<>();
            buckets[hash].add(new Entry(key, value));
            return;
        }

        Entry entry = findEntry(key);

        if (entry == null) {
            buckets[hash].add(new Entry(key, value));
        } else {
            entry.value = value;
        }
    }

    public int get(int key) {
        Entry entry = findEntry(key);
        if (entry == null) return -1;
        return entry.value;
    }

    public void remove(int key) {
        int hash = getHash(key);
        int index = -1;

        List<Entry> entries = buckets[hash];

        if (entries == null) return;

        for (int i = 0; i < entries.size(); i++) {
            Entry entry = entries.get(i);
            if (entry.key != key) continue;
            index = i;
            break;
        }

        if (index != -1) entries.remove(index);
    }

    public Entry findEntry(int key) {
        int hash = getHash(key);
        if (buckets[hash] == null) return null;

        for (Entry entry : buckets[hash]) {
            if (entry.key == key) return entry;
        }

        return null;
    }

    public boolean containsKey(int key) {
        int hash = getHash(key);

        if (buckets[hash] == null) return false;

        for (Entry entry : buckets[hash]) {
            if (entry.key == key) return true;
        }

        return false;
    }
}