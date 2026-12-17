class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>((a,b) -> b-a);
        for(int i=0;i<nums.length;i++) {
            queue.offer(nums[i]);
        }

        while(!queue.isEmpty()) {
            int val = queue.poll();
            k--;
            if(k==0) {
                return val;
            }
        }
        return 0;
    }
}
