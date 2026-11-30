// Last updated: 11/30/2026, 7:11:53 PM
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int count = 0;
        int i=0;
        int n = nums.length;
        int product = 1;

        if(k<=1) return count;

        for(int j=0;j<n;j++){
            product *= nums[j];
            while(product >= k){
                product /= nums[i];
                i++;
            }
            count += j-i+1;
        }
        return count;
    }
}