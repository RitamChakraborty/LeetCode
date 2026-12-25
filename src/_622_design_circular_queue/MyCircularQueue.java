package _622_design_circular_queue;

import java.util.*;

class MyCircularQueue {
    private static class Node {
        int val;
        Node prev;
        Node next;

        Node() {
        }

        Node(int val) {
            this.val = val;
        }

        Node(int val, Node prev, Node next) {
            this.prev = prev;
            this.next = next;
        }
    }

    private final int capacity;
    private final Node head;
    private int size;

    public MyCircularQueue(int k) {
        this.capacity = k;
        head = new Node();
        head.next = head;
        head.prev = head;
        this.size = 0;
    }

    public boolean enQueue(int value) {
        if (size == capacity) return false;
        Node node = new Node(value);
        head.prev.next = node;
        node.prev = head.prev;
        node.next = head;
        head.prev = node;
        size++;
        return true;
    }

    public boolean deQueue() {
        if (size == 0) return false;
        Node next = head.next.next;
        next.prev = head;
        head.next = next;
        size--;
        return true;
    }

    public int Front() {
        if (size == 0) return -1;
        return head.next.val;
    }

    public int Rear() {
        if (size == 0) return -1;
        return head.prev.val;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    private void print() {
        StringJoiner sj = new StringJoiner(",", "[", "]");
        Node temp = head.next;
        while (temp != head) {
            sj.add(String.valueOf(temp.val));
            temp = temp.next;
        }

        System.out.println(sj.toString());
    }
}
