// Last updated: 11/30/2026, 7:10:31 PM
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int lSum = 0;
        int rSum = 0;

        for (int i = 0; i < k; i++) {
            lSum += cardPoints[i];
        }
        int totalSum = lSum + rSum;
        int left = k-1;
        int right = n;
        while(left >= 0){
            lSum -= cardPoints[left];
            left--;
            right--;
            rSum += cardPoints[right];
            totalSum = Math.max(totalSum, lSum + rSum);
        }
        return totalSum;
    }
}