// Last updated: 11/30/2026, 7:08:14 PM
class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = n;
        int mid = low + (high - low) / 2;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (nums[mid] == nums[i])
                count++;
        }

        if (count > 1)
            return false;
        return true;
    }
}