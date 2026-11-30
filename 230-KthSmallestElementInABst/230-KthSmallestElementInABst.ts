// Last updated: 11/30/2026, 7:17:02 PM
/**
 * Definition for a binary tree node.
 * class TreeNode {
 *     val: number
 *     left: TreeNode | null
 *     right: TreeNode | null
 *     constructor(val?: number, left?: TreeNode | null, right?: TreeNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.left = (left===undefined ? null : left)
 *         this.right = (right===undefined ? null : right)
 *     }
 * }
 */

function kthSmallest(root: TreeNode | null, k: number): number {
    let count: number = 0;
    let ans: number = 0;
    
    function inorderTraversal(root: TreeNode): void{
        if(root == null) return;

        inorderTraversal(root.left);
        count++;
        if(count == k){
            ans = root.val;
            return;
        }
        inorderTraversal(root.right);
    }

    inorderTraversal(root);
    return ans;
};