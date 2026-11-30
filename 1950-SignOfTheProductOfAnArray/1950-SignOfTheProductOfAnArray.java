// Last updated: 11/30/2026, 7:10:04 PM
class Solution {
    public int arraySign(int[] nums) {
        int numNeg = 0;
        boolean zero = false;

        for(int i=0; i<nums.length; i++){
            if(nums[i] < 0) numNeg++;
            if(nums[i] == 0){
                zero = true;
                break;
            }
        }
        if(zero) return 0;
        if(numNeg % 2 == 0) return 1;
        return -1;
    }
}