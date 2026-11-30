// Last updated: 11/30/2026, 7:14:08 PM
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
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        depth(root);
        return maxSum;
    }
    private int depth(TreeNode root){
        if(root == null) return 0;

        int lh = Math.max(0, depth(root.left));
        int rh = Math.max(0, depth(root.right));

        maxSum = Math.max(maxSum, lh + root.val + rh);
        return root.val + Math.max(lh, rh);
    }
}