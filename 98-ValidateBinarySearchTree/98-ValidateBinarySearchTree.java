// Last updated: 11/30/2026, 7:37:29 PM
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
    List<Integer> li = new ArrayList<>();
    public boolean isValidBST(TreeNode root) {
        inorder(root);

        for(int i=1; i<li.size(); i++){
            if(li.get(i-1) >= li.get(i)) return false;
        }

        return true;
    }
    public void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        li.add(root.val);
        inorder(root.right);
    }
}