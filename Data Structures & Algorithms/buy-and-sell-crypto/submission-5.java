class Solution {
    public int maxProfit(int[] prices) {
        
        int l = 0;
        int r = 1;

        int currBest = 0;

        while(r < prices.length) {
            if(prices[l] > prices[r]) {
                l = r;
            }

            currBest = Math.max(currBest, prices[r] - prices[l]);
            r++;
        }

        return currBest;
    }
}
