// Last updated: 11/30/2026, 7:09:06 PM
class Solution {
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int count = 0; for(int i=0; i<hours.length; i++) if(hours[i] >= target) count++; return count;
    }
}