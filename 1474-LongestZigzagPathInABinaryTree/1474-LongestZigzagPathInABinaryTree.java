// Last updated: 12/2/2026, 10:51:14 AM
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
    int length = 0;
    public int longestZigZag(TreeNode root) {
        dfs(root, 0, 0);
        return length;
    }
    public void dfs(TreeNode root, int flips, int currLen){
        if(root == null) return;

        length = Math.max(currLen, length);

        if(flips == 0){
            dfs(root.left, 1, currLen+1);
            dfs(root.right, 0, 1);
        } else {
            dfs(root.right, 0, currLen + 1);
            dfs(root.left, 1, 1);
        }
    }
}