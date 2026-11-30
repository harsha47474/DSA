// Last updated: 11/30/2026, 7:09:43 PM
class Solution {
    public int countElements(int[] nums) {
        int small=Integer.MAX_VALUE;
        int large=Integer.MIN_VALUE;
        int count=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>large){
                large=nums[i];
            }

            if(nums[i]<small){
                small=nums[i];
            }
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]!=small && nums[i]!=large){
                count++;
            }
        }


        return count;
    }
}