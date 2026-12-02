// Last updated: 12/2/2026, 7:54:11 PM
class Solution {
    public int maxProfit(int[] prices) {
        int min = Integer.MAX_VALUE;
        int n = prices.length;
        int maxProfit = 0;

        for(int i = 0; i<n; i++){
            if(prices[i] < min){
                min = prices[i];
            }

            int profit = prices[i] - min;

            if(profit > maxProfit){
                maxProfit = profit;
            }
        }

        return maxProfit;
    }
}