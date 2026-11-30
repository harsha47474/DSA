// Last updated: 11/30/2026, 7:10:01 PM
class Solution {
    public int sumBase(int n, int k) {
        int ans = 0;
        
        while (n != 0) {
            ans += n % k;
            n /= k;           
        }
        
        return ans;
    }
}
