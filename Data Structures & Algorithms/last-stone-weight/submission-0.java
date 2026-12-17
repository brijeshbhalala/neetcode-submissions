class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)-> b-a);
        for(int i=0;i<stones.length;i++) {
            queue.add(stones[i]);
        }


        while(!queue.isEmpty() && queue.size()>1) {
            int top = queue.poll();
            int secondTop = queue.poll();
            if(top!=secondTop) {
                queue.add(Math.abs(secondTop-top));
            }
        }

        if(queue.size()>0) {
            return queue.poll();
        }
        return 0;
    }
}
