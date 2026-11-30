// Last updated: 11/30/2026, 7:12:08 PM
class Solution {
    public int singleNonDuplicate(int[] nums) {
       int n = nums.length;
       int left = 1;
       int right = n-2;
       if(n==1){
        return nums[0];
       }
       if(nums[0]!= nums[1]) return nums[0];
       if(nums[n-1]!= nums[n-2]) return nums[n-1];

        while(left<=right){
            int mid = left + (right - left)/2;
            if(nums[mid-1]!= nums[mid] && nums[mid+1]!= nums[mid]){
                return nums[mid];
            }
            if(mid%2==0){
                if(nums[mid+1]==nums[mid]){
                    left = mid+1;
                }else{
                    right = mid-1;
                }
            }else{
                if(nums[mid-1]== nums[mid]){
                    left = mid+1;
                }else{
                    right = mid-1;
                }
            }
        }
        return nums[n-1];
    }
}