// Last updated: 11/30/2026, 7:15:14 PM
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> elems = new ArrayList<>();
        
        // Edge case handling
        if (matrix == null || matrix.length == 0) {
            return elems;
        }

        int m = matrix.length;    // rows
        int n = matrix[0].length; // cols

        int left = 0;
        int right = n - 1;
        int top = 0;
        int bottom = m - 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                elems.add(matrix[top][i]);
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                elems.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) { 
                for (int i = right; i >= left; i--) {
                    elems.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    elems.add(matrix[i][left]);
                }
                left++;
            }
        }

        return elems;
    }
}
