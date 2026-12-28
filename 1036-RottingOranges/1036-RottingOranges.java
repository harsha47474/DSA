// Last updated: 12/28/2026, 2:01:13 PM
class Solution {

    public int numberOfNodesToGetRotten(int[][] grid, int nodes, int r, int c, boolean[][] visited) {
        int m = grid.length;
        int n = grid[0].length;

        if (r < 0 || r >= m || c < 0 || c >= n)
            return Integer.MAX_VALUE;

        if (visited[r][c] || grid[r][c] == 0)
            return Integer.MAX_VALUE;

        if (grid[r][c] == 2) {
            return nodes;
        }

        visited[r][c] = true;

        int n1 = numberOfNodesToGetRotten(grid, nodes + 1, r + 1, c, visited);
        int n2 = numberOfNodesToGetRotten(grid, nodes + 1, r - 1, c, visited);
        int n3 = numberOfNodesToGetRotten(grid, nodes + 1, r, c + 1, visited);
        int n4 = numberOfNodesToGetRotten(grid, nodes + 1, r, c - 1, visited);

        visited[r][c] = false;

        return Math.min(Math.min(n1, n2), Math.min(n3, n4));
    }

    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];

        int minMins = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int node = numberOfNodesToGetRotten(grid, 0, i, j, visited);
                    minMins = Math.max(node, minMins);

                    if (minMins == Integer.MAX_VALUE)
                        return -1;
                }
            }
        }

        return minMins;
    }
}