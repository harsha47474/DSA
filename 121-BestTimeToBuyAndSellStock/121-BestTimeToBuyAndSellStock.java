// Last updated: 12/2/2026, 7:51:16 PM
class Solution {
    public int maxProfit(int[] prices) {
        // 1. i will calculate the maximum days for every index from today to the prior days forth
        // 2. then i will traverse the array again and substract it with the respecitive indexes in the lift days forward and the max willl be the answer

        int max = 0; 
        int n = prices.length;
        int[] lifts = new int[n];
        lifts[n-1] = prices[n-1];
        
        for(int i=n-2; i>=0; i--){
            lifts[i] = Math.max(prices[i], lifts[i+1]);
        }

        for(int i=0; i<n; i++){
            int profit = lifts[i] - prices[i];
            if(profit > max){
                max = profit;
            }
        }

        return max;
    }
}