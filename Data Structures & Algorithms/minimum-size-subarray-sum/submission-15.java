class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // if (nums.length == 0) return 0;

        // int left=0, right=0, minLen=Integer.MAX_VALUE;
        // int sum = nums[0];
        // while(right<nums.length) {
        //     sum += nums[right];
        //     right++;
        //     while(sum>=target) {
        //         minLen = Math.min(minLen, right-left);
        //         sum-=nums[left];
        //         left++;
        //     }
        // }
        // return minLen == Integer.MAX_VALUE ? 0 : minLen;

        if (nums.length == 0) return 0;

        int left = 0, right = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        while (right < nums.length) {

            sum += nums[right];
            right++;

            while (sum >= target) {
                minLen = Math.min(minLen, right - left);
                sum -= nums[left];
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}