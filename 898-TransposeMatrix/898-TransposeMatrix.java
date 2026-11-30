// Last updated: 11/30/2026, 7:11:32 PM
class Solution {
    public int[][] transpose(int[][] matrix) {
        int R = matrix.length;
        int C = matrix[0].length;
        
        int[][] transposed = new int[C][R];
        
        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                transposed[c][r] = matrix[r][c];
            }
        }
        return transposed;
    }
}
