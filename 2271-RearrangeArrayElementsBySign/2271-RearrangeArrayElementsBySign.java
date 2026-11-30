// Last updated: 11/30/2026, 7:09:42 PM
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int newArray[] = new int[n];
        int pos = 0;
        int neg = 1;
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                newArray[pos] = nums[i];
                pos= pos+2;
            }else{
                newArray[neg] = nums[i];
                neg = neg+2;
            }
        }
        return newArray;
    }
}