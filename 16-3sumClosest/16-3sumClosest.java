// Last updated: 11/30/2026, 7:15:58 PM
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        int ans = nums[0] + nums[1] + nums[2];
        
        for(int i=0; i<n-2; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            int l = i+1;
            int r = n - 1;
            while(l<r){
                int sum = nums[l] + nums[r] + nums[i];
                if(sum == target){
                    return sum;
                }
                else if(sum < target){
                    l++;
                }else {
                    r--;
                }

                if(Math.abs(target - sum) < Math.abs(ans - target)) ans = sum;
            }
        }

        return ans;
    }
}