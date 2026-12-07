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
    Map<Integer, Integer> inMap = new HashMap<>();
    int preIdx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }

        return build(preorder, 0, inorder.length - 1);        
    }

    private TreeNode build(int[] preorder, int l, int r) {
        if (l > r) {
            return null;
        }

        int preVal = preorder[preIdx++];
        TreeNode n = new TreeNode(preVal);

        int inorderIdx = inMap.get(preVal);

        n.left = build(preorder, l, inorderIdx - 1);
        n.right = build(preorder, inorderIdx + 1, r);

        return n;
    }
}
