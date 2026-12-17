class Solution {
    public int maxArea(int[] heights) {
        int result=0, left=0, right=heights.length-1;
        while(left<right) {
            int area = (right-left) * Math.min(heights[left], heights[right]);
            result = Math.max(result, area);
            if (heights[left]<heights[right]){
                left++;
            } else if (heights[left]>heights[right]){
                right--;
            } else {
                left++;
                right--;
            }
        }
        return result;
    }
}
