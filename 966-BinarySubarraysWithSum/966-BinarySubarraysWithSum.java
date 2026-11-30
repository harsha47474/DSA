// Last updated: 11/30/2026, 7:11:14 PM
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n = nums.length;
        int l = 0;
        int r = 0;
        int count = 0;
        int sum = 0;
        int prefixZeroes = 0;

        while (r < n) {
            sum += nums[r];
            
            while(l<r && (nums[l] == 0 || sum> goal)){
                if(nums[l] == 0) prefixZeroes++;
                else prefixZeroes = 0;

                sum -= nums[l];
                l++;
            }

            if(sum == goal){
                count += prefixZeroes + 1;
            }
            r++;
        }

        return count;
    }
}