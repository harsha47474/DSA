// Last updated: 12/5/2026, 7:20:44 PM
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

class BSTIterator {
    private stack: TreeNode[] = [];
    constructor(root: TreeNode | null) {
        this.pushLeft(root);
    }

    next(): number {
        const node: TreeNode = this.stack.pop();
        if(node.right !== null){
            this.pushLeft(node.right);
        }
        return node.val;
    }

    hasNext(): boolean {
        if(this.stack.length === 0) return false;
        return true;
    }

    pushLeft(root: TreeNode | null): void {
        while(root !== null){
            this.stack.push(root);
            root = root.left;
        }
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * var obj = new BSTIterator(root)
 * var param_1 = obj.next()
 * var param_2 = obj.hasNext()
 */