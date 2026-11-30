// Last updated: 11/30/2026, 7:10:10 PM
class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if(i>0 && nums[i]<nums[i-1]){
                count++;
            }
        }
        if(nums[0]< nums[n-1] && count>0){
            return false;
        }
        return count<=1;
    }
}