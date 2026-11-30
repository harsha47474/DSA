// Last updated: 11/30/2026, 7:08:03 PM
class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        int n = nums.length;
        int l = 0;
        long ans = 0;

        for(int r=0; r<n; r++){
            if(nums[r] < minK || nums[r] > maxK){
                l = r+1;
                continue;
            }
            ans += r - l + 1; 
        }

        return ans;
    }
}