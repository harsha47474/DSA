// Last updated: 11/30/2026, 7:09:17 PM
class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] leftSum = new int[n];
        int[] rightSum = new int[n];
        int[] answer = new int[n];
        leftSum[0] = 0;
        rightSum[n - 1] = 0;


        // left sum
        for (int i = 0; i < nums.length - 1; i++) {
            leftSum[i + 1] = leftSum[i] + nums[i];
        }

        // right sum
        for (int i = n - 1; i > 0; i--) {
            rightSum[i - 1] = rightSum[i] + nums[i];
        }

        for (int i = 0; i < n; i++) {
            answer[i] = Math.abs(leftSum[i] - rightSum[i]);   
        }

        return answer;
    }
}