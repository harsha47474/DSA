// Last updated: 11/30/2026, 7:15:05 PM
class Solution {
    public int mySqrt(int x) {
        long low = 1;
        long high = x;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (mid * mid == x)
                return (int) mid;
            else if (mid * mid > x)
                high = mid - 1;
            else
                low = mid + 1;
        }

        return (int) high;
    }
}