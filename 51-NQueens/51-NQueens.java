// Last updated: 11/30/2026, 7:15:17 PM
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }
        
        boolean[] leftRow = new boolean[n];
        boolean[] upperDiagonal = new boolean[2 * n - 1];
        boolean[] lowerDiagonal = new boolean[2 * n - 1];
        
        solve(0, n, board, res, leftRow, upperDiagonal, lowerDiagonal);
        return res;
    }

    private void solve(int col, int n, char[][] board, List<List<String>> res, 
                       boolean[] leftRow, boolean[] upperDiagonal, boolean[] lowerDiagonal) {

        if (col == n) {
            res.add(construct(board));
            return;
        }

        for (int row = 0; row < n; row++) {
            if (!leftRow[row] && !upperDiagonal[row - col + n - 1] && !lowerDiagonal[row + col]) {
                
                board[row][col] = 'Q';
                leftRow[row] = true;
                upperDiagonal[row - col + n - 1] = true;
                lowerDiagonal[row + col] = true;

                solve(col + 1, n, board, res, leftRow, upperDiagonal, lowerDiagonal);

                board[row][col] = '.';
                leftRow[row] = false;
                upperDiagonal[row - col + n - 1] = false;
                lowerDiagonal[row + col] = false;
            }
        }
    }

    private List<String> construct(char[][] board) {
        List<String> internal = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            internal.add(new String(board[i]));
        }
        return internal;
    }
}
