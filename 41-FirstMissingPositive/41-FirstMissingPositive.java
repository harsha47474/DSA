// Last updated: 12/3/2026, 7:28:01 PM
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        boolean contains = false;

        for(int i=0; i<n; i++){
            if(nums[i] == 1) {
                contains = true;
                continue;
            }

            if(nums[i] <= 0 || nums[i] > n) nums[i] = 1;
        
        }

        if(!contains) return 1;

        for(int i=0; i<n; i++){
            int num = Math.abs(nums[i]);
            int idx = num - 1;

            if(nums[idx] < 0) continue;

            nums[idx] *= -1;
        }

        for(int i=0; i<n; i++){
            if(nums[i] > 0){
                return i+1;
            }
        }

        return n+1;
    }
}