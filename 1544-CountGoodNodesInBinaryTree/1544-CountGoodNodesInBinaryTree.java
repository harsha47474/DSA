// Last updated: 11/30/2026, 7:10:28 PM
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
    int count = 0;
    public int goodNodes(TreeNode root) {
        if(root == null) return count;
        dfs(root, Integer.MIN_VALUE);
        return count;
    }
    private void dfs(TreeNode root, int max){
        if(root == null) return;
        if(root.val >= max) count++;
        if(root.left != null) dfs(root.left, Math.max(root.val, max));
        if(root.right != null) dfs(root.right, Math.max(root.val, max));
    }
}