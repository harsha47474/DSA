// Last updated: 11/30/2026, 7:10:22 PM
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if((n/k)<m) return -1;
        int ans = Integer.MAX_VALUE;
        int left = 0;
        int right = 0;
        for(int i=0;i<n;i++){
            left = Math.min(left,bloomDay[i]);
            right = Math.max(right,bloomDay[i]);
        }

        while(left<=right){
            int mid=left+(right-left)/2;
            int bouqets=0;
            int consecutive=0;
            for(int i=0;i<n;i++){
                if(bloomDay[i]<=mid){
                    consecutive++;
                }else{
                    consecutive=0;
                }
                if(consecutive>=k && consecutive%k==0){
                    bouqets++;
                }
            }
            if(bouqets>=m){
                ans = mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return ans;
    }
}