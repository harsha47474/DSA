// Last updated: 12/5/2026, 7:18:00 PM
class Solution {
    public int longestNiceSubarray(int[] nums) {
        int n = nums.length;
        int l = 0;
        int runOR = 0;
        int maxLen = 0;

        for (int r = 0; r < n; r++) {
            while ((runOR & nums[r]) != 0) {
                runOR &= ~nums[l];
                l++;
            }
            runOR |= nums[r];

            maxLen = Math.max(maxLen, r - l + 1);
        }

        return maxLen;
    }
}