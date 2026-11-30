// Last updated: 11/30/2026, 7:13:30 PM
class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int majority = n/2;
        int streak=1;
        Arrays.sort(nums);
        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1]) {
                streak++;
            } else {
                if (streak > majority) {
                    return nums[i - 1];
                }
                streak = 1;
            }
        }
        return nums[n - 1]; 
    }
}