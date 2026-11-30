// Last updated: 11/30/2026, 7:15:34 PM
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] result = {-1,-1};
        int n = nums.length;
        int start = 0;
        int end = n-1;

        while(start<=end){
            int mid = start + (end - start) / 2;
            if(nums[mid]>=target){
                end = mid-1;
            }else{
                start = mid+1;
            }
        }
        if(start>=n || nums[start] != target){
            return result;
        }
        result[0] = start;

        start = 0;
        end = n-1;

        while(start<=end){
           int mid = start + (end-start)/2;
           if(nums[mid]<=target){
              start = mid+1;
           }else{
              end = mid-1;
           }
        }
        if(end<0 || nums[end] != target){
            return result;
        }
        result[1] = end;
        return result;
    }
}