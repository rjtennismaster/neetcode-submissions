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
    public int rob(TreeNode root) {
        int[] res = dfs(root);
        return Math.max(res[0], res[1]);
    }

    private int[] dfs(TreeNode root) {
        // rob this, skip this
        if (root == null) {
            return new int[] {0, 0};
        }

        int[] l = dfs(root.left);
        int[] r = dfs(root.right);

        int robThis = root.val + l[1] + r[1];
        int skipThis = Math.max(l[1], l[0]) + Math.max(r[1], r[0]);

        return new int[] {robThis, skipThis};
    }
}