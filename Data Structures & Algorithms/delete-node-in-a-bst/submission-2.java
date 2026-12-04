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
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }

        // search
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            // 1 kid
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;

            // 2 kids. get succ, rep the node, delete the succ
            TreeNode succ = root.right;
            while (succ.left != null) {
                succ = succ.left;
            }
            root.val = succ.val;
            root.right = deleteNode(root.right, succ.val);
        }

        return root;
    }
}