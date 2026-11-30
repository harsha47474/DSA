// Last updated: 11/30/2026, 7:15:18 PM
class Solution {
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1 / x;
            N *= -1;
        }
        return helper(N, x);
    }

    private double helper(long n, double x) {
        if (n == 0){
            return 1;
        }
        double half = helper(n/2, x);
        if((n % 2) == 0){
            return half * half;
        }else{
            return x * half * half;
        }
    }
}