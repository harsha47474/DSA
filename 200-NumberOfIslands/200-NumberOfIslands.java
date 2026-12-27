// Last updated: 12/27/2026, 2:51:23 PM
class Solution {

    public void dfs(char[][] grid, boolean[][] visited, int row, int col) {
        int n = grid.length;
        int m = grid[0].length;

        if (row < 0 || row >= n || col < 0 || col >= m)
            return;

        if (visited[row][col] || grid[row][col] == '0')
            return;

        visited[row][col] = true;

        dfs(grid, visited, row + 1, col);
        dfs(grid, visited, row - 1, col);
        dfs(grid, visited, row, col + 1);
        dfs(grid, visited, row, col - 1);
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int islands = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1') {
                    if (!visited[i][j]) {
                        islands++;
                        dfs(grid, visited, i, j);
                    }
                }
            }
        }

        return islands;
    }
}