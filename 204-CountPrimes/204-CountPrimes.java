// Last updated: 11/30/2026, 7:13:24 PM
class Solution {
    public int countPrimes(int n) {
        boolean[] compositeNums = new boolean[n];
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (!compositeNums[i]) {
                count++;

                for (long j = (long) i * i; j < n; j += i) {
                    compositeNums[(int) j] = true; 
                }
            }
        }

        return count;
    }
}
