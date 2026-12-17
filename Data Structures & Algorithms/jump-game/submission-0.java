class Solution {
    public boolean canJump(int[] nums) {
        int k = 0;
        boolean ans = false;

        for(int i=nums.length-1;i>=0;i--) {
            if(nums[i]>=k) {
                ans = true;
                k = 1;
            } else {
                ans = false;
                k++;
            }
        }
        return ans;
    }
}
