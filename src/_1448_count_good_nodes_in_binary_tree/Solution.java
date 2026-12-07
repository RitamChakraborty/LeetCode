package _1448_count_good_nodes_in_binary_tree;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

/**
 * DFS: Count the left and right subtree counts based comparing with the max
 * Time: O(N)
 * Space: O(H)
 */
class Solution {
    private int goodNodes(TreeNode root, int val) {
        if (root == null) return 0;
        int max = Integer.max(root.val, val);
        return (root.val >= val ? 1 : 0) + goodNodes(root.left, max) + goodNodes(root.right, max);
    }

    public int goodNodes(TreeNode root) {
        return goodNodes(root, Integer.MIN_VALUE);
    }
}