class Solution {
    public int mySqrt(int x) {
        int left = 1, right=x;
        int mid = left+(right-left)/2;
        while(left<=right) {
            mid = left+(right-left)/2;
            if(mid == x / mid) {
                return mid;
            } else if (mid < x/mid) {
                left = mid + 1;
            } else if (mid > x/mid) {
                right = mid-1;
            }
        }
        if(mid > x/mid) {
            return mid - 1;
        } else{
            return mid;
        }
    }
}