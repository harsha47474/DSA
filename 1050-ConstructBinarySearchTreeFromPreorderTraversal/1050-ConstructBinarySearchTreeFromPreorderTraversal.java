// Last updated: 12/1/2026, 12:01:16 PM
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
    public TreeNode bstFromPreorder(int[] preorder) {

        // building two sequence for inorder and preorder
        // wkt the inorder sequence of binary search tree is sorted

        int[] inorder = Arrays.copyOf(preorder, preorder.length);
        Arrays.sort(inorder); // duplicatinf preorder and sorting it to make an inorder sequence


        return buildBst(preorder, inorder, 0, inorder.length - 1, 0, preorder.length - 1);
    }

    public TreeNode buildBst(int[] preorder, int[] inorder, int inStart, int inEnd, int preStart, int preEnd){
        // stopping condition
        if(inStart > inEnd || preStart > preEnd) return null; 

        // main logic
        TreeNode root = new TreeNode(preorder[preStart]); 
        int rootIndex = findIndex(inorder, root.val);   // getting the index of the root in inorder
        root.left = buildBst(preorder, inorder, inStart, rootIndex - 1, preStart + 1, preStart + (rootIndex - inStart));
        root.right = buildBst(preorder, inorder, rootIndex + 1, inEnd, preStart+(rootIndex - inStart) + 1, preEnd);
        
        return root;
    }


    public int findIndex(int[] inorder, int val){
        for(int i=0; i<inorder.length; i++){
            if(inorder[i] == val){
                return i;
            }
        }
        return -1;
    }
}