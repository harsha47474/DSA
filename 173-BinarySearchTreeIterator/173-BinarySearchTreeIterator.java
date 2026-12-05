// Last updated: 12/5/2026, 7:20:48 PM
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

 // Intution instead of stroing the whole inorder we can just 
 // use a custom call stack that stores all left values first then we store the right ndoes
class BSTIterator {
    Deque<TreeNode> st = new ArrayDeque<>();
    public BSTIterator(TreeNode root) {
        pushLeft(root);
    }
    
    public int next() {
        TreeNode node = st.pop();
        if(node.right != null){
            pushLeft(node.right);
        }
        return node.val;
    }
    
    public boolean hasNext() {
        if(!st.isEmpty()){
            return true;
        }
        return false;
    }

    private void pushLeft(TreeNode root){
        while(root != null){
            st.push(root);
            root = root.left;
        }
    }
    
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */