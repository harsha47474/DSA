// Last updated: 12/2/2026, 7:42:46 PM
class Solution {
    public int pivotIndex(int[] nums) {
        int left = 0;
        int right = -nums[0];
        for(int num: nums){
            right += num;
        }
        
        if(left == right) return 0;

        for(int i=1; i<nums.length; i++){
            left+=nums[i-1];
            right-=nums[i];
            if(left == right){
                return i;
            }
        }

        return -1;
    }
}