// Last updated: 11/30/2026, 7:09:51 PM
class Solution {
    public int smallestEqual(int[] nums) {
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(i%10 == nums[i]) return i;
        }
        return -1;
    }
}