
class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private int height(TreeNode root) {
        // Base case
        if (root == null) {
            return 0;
        }

        // Calculate left and right subtree heights
        int left = height(root.left);
        int right = height(root.right);

        // If any subtree is unbalanced
        if (left == -1 || right == -1) {
            return -1;
        }

        // Check current node balance
        if (Math.abs(left - right) > 1) {
            return -1;
        }

        // Return height of current subtree
        return 1 + Math.max(left, right);
    }
}
