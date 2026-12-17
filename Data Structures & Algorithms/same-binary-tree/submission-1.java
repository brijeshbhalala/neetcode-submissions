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
    boolean isSame;
    public boolean isSameTree(TreeNode p, TreeNode q) {
        isSame(p, q);
        return isSame;
        
    }

    private boolean isSame(TreeNode p, TreeNode q) {
        if(Objects.isNull(p) && Objects.isNull(q)) {
            isSame = true;
            return true;
        }
        if(Objects.isNull(p) || Objects.isNull(q)) {
            isSame = false;
            return false;
        }

        if(p.val == q.val) {
            isSame = true;
            return isSame(p.left, q.left) && isSame(p.right, q.right);
        } else {
            isSame = false;
            return false;
        }

    }
}
