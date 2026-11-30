// Last updated: 11/30/2026, 7:13:01 PM
class Solution {
    public boolean isPowerOfTwo(int n) {
        return (n>0 && ((n & (n-1)) == 0));
    }
}