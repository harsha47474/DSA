// Last updated: 11/30/2026, 7:08:37 PM
class Solution {
    public long maxTotalValue(int[] nums, int k) {
        int n = nums.length;
        long maxNum = Long.MIN_VALUE;
        long minNum = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if(minNum > nums[i]) minNum = nums[i];
            if(maxNum < nums[i]) maxNum = nums[i];
        }

        long res = (maxNum - minNum)*k;
        return res;
    }
}