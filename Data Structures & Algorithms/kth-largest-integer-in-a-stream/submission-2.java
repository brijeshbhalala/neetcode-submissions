class KthLargest {
    PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)->Integer.compare(a,b));
    int largest;
    public KthLargest(int k, int[] nums) {
        largest=k;
        for(int i=0;i<nums.length;i++) {
            queue.offer(nums[i]);
            if(queue.size()>k) {
                queue.poll();
            }
        }
    }
    
    public int add(int val) {
        // System.out.println("Size: "+queue.size());
        queue.offer(val);
        if(queue.size()>largest){
            queue.poll();
        }
        // System.out.println(queue.peek());
        return queue.peek();
    }
}
