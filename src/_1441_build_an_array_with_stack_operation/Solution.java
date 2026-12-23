package _1441_build_an_array_with_stack_operation;

import java.util.ArrayList;
import java.util.List;

/**
 * Array: Any number which is not a part of the target, do both "push" and "pop" operation
 * Time: O(N)
 * Space: O(1)
 */
class Solution {
    public List<String> buildArray(int[] target, int n) {
        int j = 0;
        List<String> operations = new ArrayList<>();

        for (int i = 1; i <= target[target.length - 1] && i <= n; i++) {
            if (i == target[j]) {
                operations.add("Push");
                j++;
            } else {
                operations.add("Push");
                operations.add("Pop");
            }
        }

        return operations;
    }
}
