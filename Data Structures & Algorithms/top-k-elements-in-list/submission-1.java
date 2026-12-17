class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        for(int i=0; i<nums.length; i++) {
            if(map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i])+1);
            } else {
                map.put(nums[i], 1);
            }
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<Integer>((a,b) -> map.get(a) - map.get(b));

        for(int key : map.keySet()) {
            minHeap.offer(key);
            if(minHeap.size()>k) {
                minHeap.poll();
            }
        }
        int ans[] = new int[k];
        int c=0;
        for(int i=0; i<k; i++) {
            ans[c++] = minHeap.poll();
        }
        return ans;
    }
}
