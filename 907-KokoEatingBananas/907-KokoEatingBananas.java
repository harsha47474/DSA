// Last updated: 11/30/2026, 7:11:30 PM
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max= 0;
        int n = piles.length;
        for(int i=0;i<n;i++){
            if(piles[i]>max){
                max = piles[i];
            }
        }
        if(n == h) return max;
        int left = 1;
        int right = max;
        int ans=0;
        while(left<=right){
            int mid = left + (right - left)/2;
            long hours = 0;
            for(int i=0;i<n;i++){
                hours += (piles[i]+(long)mid-1)/mid;
            }
            if(hours<=h){
                ans = mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return ans;
    }
}