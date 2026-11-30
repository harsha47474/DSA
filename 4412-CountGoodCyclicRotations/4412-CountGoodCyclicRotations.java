// Last updated: 11/30/2026, 7:07:59 PM
class Solution {
    public int countGoodRotations(int[] nums) {
        int n = nums.length;
        int halfLen = n/2;
        long leftHalfSum = 0;
        long rightHalfSum = 0;

        for(int i=0; i<halfLen; i++){
            leftHalfSum += nums[i];
            rightHalfSum += nums[i+halfLen];
        }

        int i = 0;
        int ans = 0;
        int inverseAns = 0;
        while(i<halfLen){
            if(leftHalfSum > rightHalfSum) ans++;
            else if(leftHalfSum < rightHalfSum) inverseAns++;
            leftHalfSum = leftHalfSum - nums[i] + nums[i+halfLen];
            rightHalfSum = rightHalfSum - nums[i+halfLen] + nums[i];
            i++;
        }
        return inverseAns+ans;
    }
}