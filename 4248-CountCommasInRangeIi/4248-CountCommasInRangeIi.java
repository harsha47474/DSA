// Last updated: 11/30/2026, 7:08:23 PM
class Solution {
    public long countCommas(long n) {
        long limit = 1000;
        long ans = 0;
        while(limit <= n){
            ans += n - limit + 1;
            limit *= 1000;
        }

        return ans;
    }
}