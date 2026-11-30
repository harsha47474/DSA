// Last updated: 11/30/2026, 7:08:15 PM
class Solution {
    public int maxValidPairSum(int[] nums, int k) {
        int n = nums.length;
        int bestIthValue = nums[0];
        int maxSum = Integer.MIN_VALUE;

        for (int i = k; i < n; i++) {
            bestIthValue = Math.max(bestIthValue, nums[i-k]);
            maxSum = Math.max(maxSum, bestIthValue + nums[i]);
        }

        return maxSum;
    }
}