// Last updated: 11/30/2026, 7:10:37 PM
class Solution {
    public double angleClock(int hour, int minutes) {
            double angle = Math.abs(30 * hour - 5.5 * minutes);
            if(angle > 180) return 360 - angle;
            else return angle;
    }
}