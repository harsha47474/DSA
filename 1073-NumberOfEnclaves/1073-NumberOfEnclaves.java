// Last updated: 12/27/2026, 3:04:52 PM
class Solution {
    int nodes = 0;

    public boolean dfs(int[][] grid, boolean[][] visited, int row, int col) {
        int n = grid.length;
        int m = grid[0].length;

        if (row < 0 || row >= n || col < 0 || col >= m)
            return true;

        if (visited[row][col] || grid[row][col] == 0)
            return false;

        visited[row][col] = true;
        nodes++;

        boolean boundary = false;

        boundary |= dfs(grid, visited, row + 1, col);
        boundary |= dfs(grid, visited, row - 1, col);
        boundary |= dfs(grid, visited, row, col + 1);
        boundary |= dfs(grid, visited, row, col - 1);

        return boundary;
    }

    public int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int lands = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    if (!visited[i][j]) {
                        nodes = 0;
                        if (!dfs(grid, visited, i, j)) {
                            lands += nodes;
                        }
                    }
                }
            }
        }

        return lands;
    }

}