// Last updated: 11/30/2026, 7:13:37 PM
class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int left = 0;
        int right = n-1;

        while(left<=right){
            int mid = left + (right - left)/2;
            if(mid>0 && nums[mid-1]>nums[mid]){
                return nums[mid];
            }
            if(nums[right]>=nums[mid]){
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return nums[0];
    }
}