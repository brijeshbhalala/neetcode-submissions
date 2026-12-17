class Solution {
    public int maxProfit(int[] prices) {
        int buy=0, max=0;
        int sell=1;
        while(sell<prices.length) {
            if(prices[sell] > prices[buy]) {
                max = Math.max(max, prices[sell] - prices[buy]);
            } else {
                buy = sell;
            }
            sell++;
        }
        return max;
    }
}
