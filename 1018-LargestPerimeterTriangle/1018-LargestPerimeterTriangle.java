// Last updated: 11/30/2026, 7:11:07 PM
class Solution {
    public int largestPerimeter(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        for(int i=n-3; i>=0; i--){
            if(nums[i+2]<nums[i]+nums[i+1]){
                return nums[i] + nums[i+1] + nums[i+2];
            }
        }
        return 0;
    }
}