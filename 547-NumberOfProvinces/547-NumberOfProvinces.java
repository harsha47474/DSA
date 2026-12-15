// Last updated: 12/15/2026, 7:26:19 PM
class Solution {

    public void dfs(int[][] isConnected, int city, boolean[] visited) {
        int n = isConnected.length;

        visited[city] = true;

        for (int nextCity = 0; nextCity < n; nextCity++) {
            if (isConnected[city][nextCity] == 1) {
                if (!visited[nextCity]) {
                    dfs(isConnected, nextCity, visited);
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        boolean visited[] = new boolean[n * n];
        int provinces = 0;

        for (int city = 0; city < n; city++) {
            if (!visited[city]) {
                provinces++;
                dfs(isConnected, city, visited);
            }
        }

        return provinces;
    }
}