class Solution {
    public boolean hasDuplicate(int[] nums) {
        // boolean duplicate = false;
        // Map<Integer, Integer> map = new HashMap<>();
        // for(int num: nums){
        //     if(map.containsKey(num)){
        //         map.put(num, map.get(num)+1);
        //     } else {
        //         map.put(num, 1);
        //     }
        // }
        // for(Integer in: map.values()){
        //     if(in>1){
        //         duplicate = true;
        //         break;
        //     }
        // }
        // return duplicate;
        Set<Integer> set = new HashSet<>();
        for(Integer num : nums) {
            if(set.contains(num)) {
                return true;
            } else {
                set.add(num);
            }
        }
        return false;
    }
}