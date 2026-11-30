// Last updated: 11/30/2026, 7:10:25 PM
class Solution {
    public int[] finalPrices(int[] prices) {
        int n = prices.length;
        int[] result = new int[n];
        if(n == 1) return prices;

        for(int i=0; i<n; i++){
            int j = i+1;
            while(j<n && prices[i] < prices[j]){
                j++;
            }
            int elem;

            if(j>=n) elem = 0;
            else elem = prices[j];

            result[i] = prices[i] - elem;
        }

        return result;
    }
}