class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int ans[] = new int[2];
        // int x=0, y=nums.length-1;
        // while(x<y) {
        //     int sum = nums[x] + nums[y];
        //     if(sum == target) {
        //         ans[0] = x;
        //         ans[1] = y;
        //         break;
        //     }  else if(sum < target) {
        //         x++;
        //     }  else {
        //         y--;
        //     }     
        // }
        // return ans;
        // Map<Integer, Integer> map = new HashMap<>();
        // for(int i=0;i<nums.length;i++) {
        //     int complement = target - nums[i];
        //     if(map.containsKey(complement)) {
        //         int j = map.get(complement);
        //         if(j<i) {
        //             return new int[]{j,i};
        //         } else {
        //             return new int[]{i,j};
        //         }
        //     }
        //     map.put(nums[i], i);
        // }

        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            int complement = target - nums[i];
            if(map.containsKey(nums[i])) {
                int j = map.get(nums[i]);
                if(j<i) {
                    return new int[]{j,i};
                } else {
                    return new int[]{i,j};
                }
            }
            map.put(complement, i);
        }
        return new int[]{};
    }
}
