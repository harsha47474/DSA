// Last updated: 11/30/2026, 7:09:40 PM
class Solution {
    public int minBitFlips(int start, int goal) {

        int count = 0;
        while (goal != 0 || start != 0) {
            if ((start & 1) != (goal & 1)) {
                count++;
            }
            start = start >> 1;
            goal = goal >> 1;
        }
        return count;

    }
}