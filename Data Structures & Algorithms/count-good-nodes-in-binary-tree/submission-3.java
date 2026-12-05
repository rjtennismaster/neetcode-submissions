/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, -100);
    }

    private int dfs(TreeNode root, int max) {
        if (root == null) {
            return 0;
        }

        int count = 0;
        max = Math.max(max, root.val);
        
        if (root.val >= max) {
            count++;
        }

        count += dfs(root.left, max);
        count += dfs(root.right, max);

        return count;
    }
}
