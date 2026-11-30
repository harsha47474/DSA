// Last updated: 11/30/2026, 7:14:53 PM
class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, word, i, j, 0, rows, cols)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int idx, int rows, int cols){
        if (board[i][j] != word.charAt(idx)) {
            return false;
        }

        if(idx == word.length() - 1){
            return true;
        }
        
        char temp = board[i][j];
        board[i][j] = '#';

        boolean found = false;

        if(j > 0 && !found){
            found = dfs(board, word, i, j - 1, idx + 1, rows, cols);
        }

        if(j < cols - 1 && !found){
            found = dfs(board, word, i, j + 1, idx + 1, rows, cols);
        }

        if(i > 0 && !found){
            found = dfs(board, word, i - 1, j, idx + 1, rows, cols);
        }

        if(i < rows - 1 && !found){
            found = dfs(board, word, i + 1, j, idx + 1, rows, cols);
        }

        board[i][j] = temp;
        
        return found;
    }   
}
