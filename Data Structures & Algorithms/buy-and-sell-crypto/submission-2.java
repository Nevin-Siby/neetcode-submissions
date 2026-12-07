class Solution {
    public int maxProfit(int[] prices) {

        if(prices.length == 0){
            return 0;
        }
        
        int l = 0;
        int r = 0;
        int s = 0;

        while(r < prices.length){
            
            if(l == r || prices[l] == prices[r]){
                r++;
            }else if(prices[l]> prices[r]){
                l = r;
                r++;
            }
            else if(prices[r] > prices[l]){
                int profit = prices[r] - prices[l];
                s = Math.max(s, profit);
                r++;
            }
        }

        return s;
    }
}
