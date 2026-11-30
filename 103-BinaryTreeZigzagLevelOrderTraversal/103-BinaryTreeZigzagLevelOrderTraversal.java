// Last updated: 11/30/2026, 7:14:33 PM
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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        boolean left = true;
        queue.offer(root);
        List<List<Integer>> res = new ArrayList<>();

        if(root == null) return res;
        
        while(!queue.isEmpty()){
            List<Integer> list = new ArrayList<>();
            int size = queue.size();
            
            for(int i=0; i<size; i++){
                if(queue.isEmpty()){
                    break;
                }

                TreeNode temp = queue.remove();

                if (temp.left != null) queue.offer(temp.left);
                if (temp.right != null) queue.offer(temp.right);
                
                if (left) {
                    list.addLast(temp.val); 
                } else {
                    list.addFirst(temp.val);
                }
            }
            res.add(list);
            left = !left;
        }

        return res;
    }
}