// Last updated: 11/30/2026, 7:10:09 PM
class Solution {
    public int minOperations(String s) {
        int countOf0 = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) - '0' != i % 2)
                countOf0++;
        }
        return Math.min(countOf0, n - countOf0);
    }
}