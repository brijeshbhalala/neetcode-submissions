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
    int count = 0;
    int result;
    public int kthSmallest(TreeNode root, int k) {
        getKthSmallest(root, k);
        return result;
    }

    private void getKthSmallest(TreeNode node, int k) {
        if(node==null) return;
        getKthSmallest(node.left, k);
        count++;
        if(count == k) {
            result = node.val;
            return;
        }
        getKthSmallest(node.right, k);
    }
}

// class Solution {
//     public int kthSmallest(TreeNode root, int k) {
//         PriorityQueue<Integer> minHeap = new PriorityQueue<>();
//         getMinHeap(root, minHeap);
//         for(int i=0;i<k-1;i++) {
//             minHeap.poll();
//         }
//         return minHeap.poll();
//     }

//     private void getMinHeap(TreeNode node, PriorityQueue<Integer> minHeap) {
//         if(node==null) return;
//         minHeap.add(node.val);
//         getMinHeap(node.left, minHeap);
//         getMinHeap(node.right, minHeap);
//     }
// }
