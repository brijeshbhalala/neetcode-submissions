class Solution {
    public int minimumDifference(int[] nums, int k) {
        int left=0, right=k-1, min = Integer.MAX_VALUE;
        Arrays.sort(nums);
        while(right<nums.length) {
            int diff = Math.abs(nums[right] - nums[left]);
            min = Math.min(min, diff);
            left++;
            right++;
        }
        return min;
    }
}