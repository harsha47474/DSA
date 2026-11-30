// Last updated: 11/30/2026, 7:10:41 PM
class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;
        int range = 0;
        int ans = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            range = Math.max(range,nums[i]);
        }
        int left = 1;
        int right = range;
        while(left<=right){
            int mid = left + (right - left)/2;
            int sumOfDivisions= 0;
            for(int i=0;i<n;i++){
                sumOfDivisions += (nums[i]+mid-1)/mid;
            }
            if(sumOfDivisions<=threshold){
                ans=mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return ans;
    }
}