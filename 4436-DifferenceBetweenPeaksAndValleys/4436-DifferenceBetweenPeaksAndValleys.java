// Last updated: 11/30/2026, 7:07:50 PM
class Solution {
    public int peakValleyDifference(int[] nums) {
        int peaks   = 0;
        int valleys = 0;
        int n = nums.length;

        for(int i=1; i<n-1; i++){
            if(nums[i] > nums[i+1] && nums[i] > nums[i-1]) peaks   +=nums[i];
            if(nums[i] < nums[i+1] && nums[i] < nums[i-1]) valleys += nums[i];
        }

        return peaks - valleys;
    }
}