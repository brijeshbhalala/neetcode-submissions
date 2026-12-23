class KthLargest {
    PriorityQueue<Integer> queue;
    int largest;
    public KthLargest(int k, int[] nums) {
        queue = new PriorityQueue<>((a,b)->Integer.compare(a,b));
        largest=k;
        for(int i=0;i<nums.length;i++) {
            add(nums[i]);
        }
    }
    
    public int add(int val) {
        queue.offer(val);
        if(queue.size()>largest){
            queue.poll();
        }
        return queue.peek();
    }
}
