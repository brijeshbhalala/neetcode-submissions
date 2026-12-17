class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            set.add(nums[i]);
        }
        int result=0;
        for(int i=0;i<nums.length;i++) {
            if(!set.contains(nums[i]-1)) {
                int length = 1;
                int current = nums[i];
                while(set.contains(current+1)) {
                    current++;
                    length++;
                }
                result = Math.max(result, length);
            }
        }
        return result;
        // if(nums.length<=1) {
        //     return nums.length;
        // }
        // TreeSet<Integer> set = new TreeSet<Integer>();
        // for(int i=0;i<nums.length;i++) {
        //     set.add(nums[i]);
        // }
        // int k=0;
        // for(Integer num : set) {
        //     nums[k++] = num;
        // }
        // int left = 0, right=1, max=1;
        // while(right<nums.length) {
        //     if(right-left>1) {
        //        if(nums[right]-nums[right-1]==1) {
        //             max=Math.max(max, right-left+1);
        //             right++;
        //        } else {
        //             left = right;
        //             right++;
        //        }
        //     } else{
        //         if(nums[right] - nums[left] == 1) {
        //             max=Math.max(max, right-left+1);
        //             right++;
        //         } else {
        //             left++;
        //             right++;
        //         }
        //     }
        // }
        // return max;
        // Set<Integer> set = new HashSet<>();
        // for(int num: nums) {
        //     set.add(num);
        // }
        // int maxLength = 0;
        // for(int num : set) {
        //     if(!set.contains(num-1)) {
        //         int current = num;
        //         int length = 1;

        //         while(set.contains(current+1)) {
        //             length++;
        //             current++;
        //         }
        //         maxLength = Math.max(length, maxLength);
        //     }
        // }
        // return maxLength;
    }
}
