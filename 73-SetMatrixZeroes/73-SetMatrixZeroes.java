// Last updated: 11/30/2026, 7:15:02 PM
class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean firstRowZero = false;
        boolean firstColZero = false;

        // step 1: check if row or col have zero
        // check rows
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstRowZero = true;
                break;
            }
        }

        // check columns
        for (int i = 0; i < n; i++) {
            if (matrix[0][i] == 0) {
                firstColZero = true;
                break;
            }
        }

        // step 2: if any indexes have zero turn its corrospoint first row and col zero
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // step 3: if any element have its corrosponding row as zero then turn that element as zero as well
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[0][j] == 0 || matrix[i][0] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // step 4: now if first row has zero then make all the row element zero similarly for col
        if(firstRowZero){
            for(int i=0; i<m; i++){
                matrix[i][0] = 0;
            }
        }
        if(firstColZero){
            for(int i=0; i<n; i++){
                matrix[0][i] = 0;
            }
        }
    }
}