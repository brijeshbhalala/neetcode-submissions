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
    // public boolean isSubtree(TreeNode root, TreeNode subRoot) {
    //     if(Objects.isNull(root)) {
    //         return false;
    //     }

    //     if(isSame(root, subRoot)) {
    //         return true;
    //     }
    //     return isSame(root.left, subRoot) || isSame(root.right, subRoot);
    // }

    // private boolean isSame(TreeNode root, TreeNode subRoot) {
    //     if(Objects.isNull(root) && Objects.isNull(subRoot)) {
    //         return true;
    //     }
    //     if(Objects.isNull(root) || Objects.isNull(subRoot)) {
    //         return false;
    //     }

    //     if(root.val != subRoot.val) {
    //         return false;
    //     }

    //     return isSame(root.left, subRoot.left) && isSame(root.right, subRoot.right);
    // }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;

        if (isSameTree(root, subRoot)) return true;

        return isSubtree(root.left, subRoot) 
            || isSubtree(root.right, subRoot);
    }

    private boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;

        if (p.val != q.val) return false;

        return isSameTree(p.left, q.left) 
            && isSameTree(p.right, q.right);
    }
}
