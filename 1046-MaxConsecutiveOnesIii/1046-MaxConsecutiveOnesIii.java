// Last updated: 11/30/2026, 7:11:01 PM
class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int l = 0;
        int r = 0;
        int maxCount = 0;
        int zeroes = 0;

        while (r < n) {
            if (nums[r] == 0)
                zeroes++;
            if (zeroes > k) {
                if (nums[l] == 0) {
                    zeroes--;
                }
                l++;
            }

            if (zeroes <= k) {
                int length = r - l + 1;
                maxCount = Math.max(maxCount, length);
            }
            r++;
        }

        return maxCount;
    }
}