// Last updated: 11/30/2026, 7:14:11 PM
class Solution {
    public int maxProfit(int[] prices) {
        int buyingPrice = Integer.MAX_VALUE;
        int sellingPrice = Integer.MIN_VALUE;

        for(int i=0;i<prices.length;i++){
            if(prices[i]<buyingPrice){
                buyingPrice = prices[i];
            }
            int profit =prices[i] - buyingPrice;
            if(profit>sellingPrice){
                sellingPrice = profit;
            }
        }
        return sellingPrice;
    }
}