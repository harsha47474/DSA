// Last updated: 11/30/2026, 7:09:34 PM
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
    public int amountOfTime(TreeNode root, int start) {
        Map<TreeNode, TreeNode> parents = new HashMap<>();
        markParentNodes(parents, root);
        TreeNode startNode = searchTheTreeNode(root, start);

        int time = 0;
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();
        q.offer(startNode);
        visited.add(startNode);

        while (!q.isEmpty()) {
            int size = q.size();
            boolean spread = false;
            for (int i = 0; i < size; i++) {
                TreeNode temp = q.poll();

                if (temp.left != null && !visited.contains(temp.left)) {
                    q.offer(temp.left);
                    visited.add(temp.left);
                    spread = true;
                }

                if (temp.right != null && !visited.contains(temp.right)) {
                    q.offer(temp.right);
                    visited.add(temp.right);
                    spread = true;
                }

                TreeNode parent = parents.get(temp);

                if (parent != null && !visited.contains(parent)) {
                    q.offer(parent);
                    visited.add(parent);
                    spread = true;
                }
            }

            if (spread) {
                time++;
            }
        }

        return time;
    }

    public void markParentNodes(Map<TreeNode, TreeNode> map, TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode temp = q.poll();
            if (temp.left != null) {
                map.put(temp.left, temp);
                q.offer(temp.left);
            }
            if (temp.right != null) {
                map.put(temp.right, temp);
                q.offer(temp.right);
            }
        }
    }

    public TreeNode searchTheTreeNode(TreeNode root, int start) {
        if (root == null)
            return null;
        if (root.val == start)
            return root;
        TreeNode leftVal = searchTheTreeNode(root.left, start);
        if (leftVal != null)
            return leftVal;
        TreeNode rightVal = searchTheTreeNode(root.right, start);
        if (rightVal != null)
            return rightVal;

        return rightVal != null ? rightVal : leftVal;
    }
}