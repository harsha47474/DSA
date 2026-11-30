// Last updated: 11/30/2026, 7:09:00 PM
class Solution {
    public boolean isReachableAtTime(int sx, int sy, int fx, int fy, int t) {
        int xDist = Math.abs(fx-sx);
        int yDist = Math.abs(fy-sy);

        if(xDist == 0 && yDist == 0) return t != 1;
        return xDist <= t && yDist <= t;
    }
}