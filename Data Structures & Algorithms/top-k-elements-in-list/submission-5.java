class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>(); 
        for(int num: nums) {
            frequency.put(num, frequency.getOrDefault(num, 0)+1);
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>((a, b) -> frequency.get(a) - frequency.get(b));

        for(int key: frequency.keySet()) {
            queue.offer(key);

            if(queue.size()>k) {
                queue.poll();
            }
        }
        int result[] = new int[k];
        int x=0;
        while(queue.size()>0) {
            result[x++] = queue.poll();
        }
        return result;
    }
}
