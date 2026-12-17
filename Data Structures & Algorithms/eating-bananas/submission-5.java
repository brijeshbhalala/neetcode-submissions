class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0, result=Integer.MAX_VALUE;
        for(int i=0;i<piles.length;i++) {
            if(piles[i]>max) {
                max = piles[i];
            }
        }
        int left=1, right=max;
        while(left<=right) {
            int mid = left+ (right-left)/2;
            int sum=0;
            for(int j=0; j<piles.length;j++) {
                sum+= (piles[j]%mid)>0? (piles[j]/mid)+1 : (piles[j]/mid);
            }

            if(sum<=h) {
                result = mid;
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        
        return result;
    }
}
