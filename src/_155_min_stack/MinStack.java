package _155_min_stack;

import java.util.ArrayList;

/**
 * Stack: Consider keeping the min value for every index
 * Time: O(1)
 * Space: O(n)
 */
class MinStack {
    private final ArrayList<Integer> stack;
    private final ArrayList<Integer> minStack;
    private Integer min = null;

    public MinStack() {
        stack = new ArrayList<>();
        minStack = new ArrayList<>();
    }

    public void push(int value) {
        stack.add(value);

        if (minStack.isEmpty()) {
            min = value;
        }

        min = Integer.min(min, value);
        minStack.add(min);
    }

    public void pop() {
        if (stack.isEmpty()) return;
        stack.removeLast();
        minStack.removeLast();

        if (minStack.isEmpty()) {
            min = null;
        } else {
            min = minStack.getLast();
        }
    }

    public int top() {
        return stack.getLast();
    }

    public int getMin() {
        if (min == null) return -1;
        return min;
    }
}

/**
 * Stack, LinkedList: LinkedList stack implementation with local minima
 * Time: O(1)
 * Space: O(1)
 */
class MinStack1 {
    static class Node {
        int val;
        int min;
        Node next;

        Node(int val, int min, Node next) {
            this.val = val;
            this.min = min;
            this.next = next;
        }
    }

    private Node head;

    public void push(int value) {
        if (head == null) {
            head = new Node(value, value, null);
        } else {
            head = new Node(value, Integer.min(head.min, value), head);
        }
    }

    public void pop() {
        head = head.next;
    }

    public int top() {
        return head.val;
    }

    public int getMin() {
        return head.min;
    }
}