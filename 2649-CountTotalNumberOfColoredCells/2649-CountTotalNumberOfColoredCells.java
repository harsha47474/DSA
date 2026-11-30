// Last updated: 11/30/2026, 7:09:20 PM
class Solution {
    public long coloredCells(int n) {
        long diff = 0;
        long count = 1;
        for(int i=1; i<=n; i++){
            count += diff;
            diff += 4;
        }

        return count;
    }
}