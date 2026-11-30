// Last updated: 11/30/2026, 7:15:15 PM
class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        if (n == 0)
            return 0;
        int maxCount = nums[0];
        int count = nums[0];

        for (int i = 1; i < n; i++) {
            count = Math.max(nums[i], count + nums[i]);
            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}