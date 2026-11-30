// Last updated: 11/30/2026, 7:14:36 PM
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
    public boolean isSymmetric(TreeNode root) {
        return symmetricTree(root.left, root.right);
    }
    private boolean symmetricTree(TreeNode p, TreeNode q){
        if(p == null && q == null) return true;
        if((p == null && q != null) || (p != null && q== null)) return false;

        boolean left = symmetricTree(p.left, q.right);
        boolean right = symmetricTree(p.right, q.left);

        return (left && right) && (p.val == q.val);
    }
}