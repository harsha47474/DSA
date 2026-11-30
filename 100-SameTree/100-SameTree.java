// Last updated: 11/30/2026, 7:14:38 PM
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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return checkIdentical(p, q);
    }
    private boolean checkIdentical(TreeNode p, TreeNode q){
        if(p == null && q == null) return true;
        if((p == null && q != null) || (q == null && p != null)) return false;
        
        boolean left = checkIdentical(p.left, q.left);
        boolean right = checkIdentical(p.right, q.right);

        if(!left || !right) return false;

        return p.val == q.val;
    }
}