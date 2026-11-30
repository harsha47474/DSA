// Last updated: 11/30/2026, 7:09:54 PM
class Solution {
    static final long MOD = 1_000_000_007;

    public int countGoodNumbers(long n) {
        long even = (n + 1) / 2;
        long odd = n / 2;

        long ans = (power(5, even) * power(4, odd)) % MOD;
        return (int) ans;
    }

    private long power(long base, long exp) {
        long result = 1;

        while(exp>0){
            if(exp%2 == 1){
                result = result * base % MOD;
            }
            exp = exp/2;
            base = base*base%MOD;           
        }
        return result;
    }
}