// Last updated: 11/30/2026, 7:08:12 PM
class Solution {
    public int maxDigitRange(int[] nums) {
        int ans = 0;
        int maxDigitRange = 0;
        int n = nums.length;

        for (int num : nums) {
            int largestDigit = Integer.MIN_VALUE;
            int smallestDigit = Integer.MAX_VALUE;

            int temp = num;
            while (temp > 0) {
                int digit = temp % 10;
                temp = temp / 10;

                largestDigit = Math.max(digit, largestDigit);
                smallestDigit = Math.min(digit, smallestDigit);
            }

            if ((largestDigit - smallestDigit) > maxDigitRange) {
                maxDigitRange = largestDigit - smallestDigit;
                ans = num;
            } else if ((largestDigit - smallestDigit) == maxDigitRange) {
                ans += num;
            }
        }

        return ans;
    }
}