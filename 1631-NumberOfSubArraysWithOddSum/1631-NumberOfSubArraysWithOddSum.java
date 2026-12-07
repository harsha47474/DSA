// Last updated: 12/7/2026, 10:46:29 PM
class Solution {
    public int numOfSubarrays(int[] arr) {
        // calculate the number of odd and even prefix sum occuring before the current prefix sum
        // if the current prefix sum is odd then add the number of evens encountered in the ans
        // if the current prefix sum is even then add the number of odds encountered in the ans

        final int MOD = 1_000_000_007;
        long even = 1;
        long odd = 0;
        long ans = 0;
        long prefixSum = 0;

        for (int num : arr) {
            prefixSum += num;
            if ((prefixSum & 1) == 0) {
                ans = (ans + odd) % MOD;
                even++;
            } else {
                ans = (ans + even) % MOD;
                odd++;
            }
        }

        return (int) ans;
    }
}