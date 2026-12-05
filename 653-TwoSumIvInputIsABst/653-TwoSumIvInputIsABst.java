// Last updated: 12/5/2026, 7:19:28 PM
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
    List<Integer> list = new ArrayList<>();
    public boolean findTarget(TreeNode root, int k) {
        return traverse(root, k);
    }
    private boolean traverse(TreeNode root, int k) {
        if(root == null) return false;
        if(list.contains(root.val)) return true;
        list.add(k - root.val);

        return traverse(root.left, k) || traverse(root.right, k);  
    }
}