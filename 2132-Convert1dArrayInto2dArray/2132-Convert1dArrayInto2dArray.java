// Last updated: 11/30/2026, 7:09:52 PM
class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
        if (m * n != original.length)
            return new int[][] {};
        int[][] matrix = new int[m][n];
        for (int i = 0; i < original.length; i++) {
            matrix[i / n][i % n] = original[i];
        }

        return matrix;
    }
}