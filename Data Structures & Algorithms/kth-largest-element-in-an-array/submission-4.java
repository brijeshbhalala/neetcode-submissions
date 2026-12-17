class Solution {
    public int findKthLargest(int[] nums, int k) {
        // PriorityQueue<Integer> queue = new PriorityQueue<>();
        // for(int i=0;i<nums.length;i++) {
        //     queue.offer(nums[i]);

        //     if(queue.size()>k) {
        //         queue.poll();
        //     }
        // }

        // return queue.peek();









        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for(int i=0;i<nums.length;i++) {
            minHeap.offer(nums[i]);

            if(minHeap.size()>k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }
}
