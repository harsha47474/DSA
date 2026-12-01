// Last updated: 12/1/2026, 10:33:47 AM
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        if(p == root || q == root) return root;

        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode r = queue.poll();
            if(p.val < r.val && q.val > r.val || p.val > r.val && q.val < r.val) return r;
            if(p == r || q == r) return r;

            if(r.left != null) queue.offer(r.left);
            if(r.right != null) queue.offer(r.right);
        }

        return null;
    }
}