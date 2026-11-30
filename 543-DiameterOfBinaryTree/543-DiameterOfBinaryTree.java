// Last updated: 11/30/2026, 7:12:06 PM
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
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        maxPath(root);
        return diameter;
    }
    private int maxPath(TreeNode root){
        if(root == null) return 0;

        int lh = maxPath(root.left);
        int rh = maxPath(root.right);

        diameter = Math.max(diameter, lh + rh);

        return 1 + Math.max(lh,rh);
    }
}