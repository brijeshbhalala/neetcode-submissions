class Solution {
    public int lastStoneWeight(int[] stones) {
    //     PriorityQueue<Integer> queue = new PriorityQueue<>((a,b)-> b-a);
    //     for(int i=0;i<stones.length;i++) {
    //         queue.add(stones[i]);
    //     }


    //     while(queue.size()>1) {
    //         int top = queue.poll();
    //         int secondTop = queue.poll();
    //         if(top!=secondTop) {
    //             queue.add(Math.abs(secondTop-top));
    //         }
    //     }

    //     if(queue.size()>0) {
    //         return queue.poll();
    //     }
    //     return 0;


        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b)-> b-a);
        for(int i=0;i<stones.length;i++) {
            maxHeap.offer(stones[i]);
        }

        while(maxHeap.size()>1) {
            Integer firstNum = maxHeap.poll();
            Integer secondNum = maxHeap.poll();
            if(firstNum != secondNum) {
                Integer difference = firstNum - secondNum;
                maxHeap.offer(difference);
            }
        }
        if(!maxHeap.isEmpty()) {
            return maxHeap.poll();
        }
        return 0;
    }
}
