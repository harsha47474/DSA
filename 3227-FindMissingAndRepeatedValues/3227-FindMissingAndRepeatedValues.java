// Last updated: 11/30/2026, 7:08:51 PM
class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        long x = (long) n * (long) n;
        long Sn = (x * (x + 1)) / 2;
        long Sn2 = (x * (x + 1) * (2 * x + 1)) / 6;
        
        long S = 0, S2 = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                long val = grid[i][j];
                S += val;
                S2 += val * val;
            }
        }

        long val1 = S - Sn; 
        long val2 = (S2 - Sn2) / val1;
        
        long repeating = (val1 + val2) / 2;
        long missing = val2 - repeating;
        
        return new int[] {(int) repeating, (int) missing};
    }
}
