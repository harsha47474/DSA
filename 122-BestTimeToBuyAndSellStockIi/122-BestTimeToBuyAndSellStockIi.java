// Last updated: 12/3/2026, 6:47:52 PM
class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int n = prices.length;
        
        for(int i=1; i<n; i++){
            if(prices[i] - prices[i-1] > 0){
                profit += prices[i] - prices[i-1];
            }
        }

        return profit;
    }
}