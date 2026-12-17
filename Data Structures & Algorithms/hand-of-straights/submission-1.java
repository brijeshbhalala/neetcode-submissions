class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length%groupSize!=0) return false;

        Map<Integer, Integer> map = new TreeMap<Integer, Integer>();
        for(int num : hand) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        for(int num: map.keySet()) {
            int freq = map.getOrDefault(num, 0);
            if(freq>0) {
                for(int i=0;i<groupSize;i++) {
                    int curr = num + i;
                    if(map.getOrDefault(curr,0)<freq) {
                        return false;
                    }
                    map.put(curr, map.get(curr)-freq);
                }
            }
        }
        return true;
    }
}
