class Solution {
    public int maxProfit(int[] prices) {
        int lItr = 0;
        int rItr = 1;
        if (prices.length == 1){
            return 0;
        }

        int ans = 0;

        while(rItr < prices.length){
            int currProf = prices[rItr] - prices[lItr];
            ans = Math.max(currProf, ans);
            if(prices[lItr] > prices[rItr]){
                lItr = rItr;
            }
            ++rItr;
        }
        return ans;
    }
}
