// Last updated: 12/3/2026, 6:39:53 PM
class Solution {
    public int[] productExceptSelf(int[] nums) {
        // 1. Create a suffix array
        // 2. Create a prefix array
        // 3. store elements according using the formula 
                // prefix[i] = nums[i-1] * prefix[i-1];
        // 4. multiply both array and get the answer

        int n = nums.length;
        int[] suffix = new int[n];
        suffix[n-1] = 1;

        for(int i=n-2; i>=0; i--){
            suffix[i] = nums[i+1] * suffix[i+1];
        }

        int ans[] = new int[n];
        int prefix = 1;

        for(int i=0; i<n; i++){
            ans[i] = prefix * suffix[i];
            prefix *= nums[i];
        }

        return ans;
    }
}