package _98_validate_binary_search_tree;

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
 * DSF: Keep track of the left & right boundary
 * Time: O(N)
 * Space: O(H)
 */
class Solution {
    public boolean isValid(TreeNode root, long left, long right) {
        if (root == null) return true;
        long val = root.val;

        return left < val &&
                val < right &&
                isValid(root.left, left, val) &&
                isValid(root.right, val, right);
    }

    public boolean isValidBST(TreeNode root) {
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}
