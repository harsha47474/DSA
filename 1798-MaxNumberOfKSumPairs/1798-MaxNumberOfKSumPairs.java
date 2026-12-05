// Last updated: 12/5/2026, 7:18:24 PM
class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0;
        int r = nums.length - 1;
        int count = 0;
        
        while(l < r){
            int sum = nums[l] + nums[r];
            if(sum == k) {
                l++;
                r--;
                count++;
            } else if (sum < k) l++;
            else r--;
        }

        return count;
    }
}