// Last updated: 11/30/2026, 7:10:59 PM
class Solution {
    public int shipWithinDays(int[] weights, int k) {
        int n = weights.length;
        int left = 0;
        int right = 0;
        int ans = 0;
        for(int i=0;i<n;i++){
            left = Math.max(left,weights[i]);
            right+=weights[i];
        }
        if(n==1) return right;

        while(left<=right){
            int mid = left + (right - left)/2;
            int days = 0;
            int count = 1;
            for(int i = 0;i<n;i++){
                if(days+weights[i]<=mid){
                    days+=weights[i];
                }else{
                    count++;
                    days=weights[i];
                }
            }
            if(count<=k){
                ans = mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return ans;
    }
}