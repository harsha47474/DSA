// Last updated: 12/28/2026, 1:13:59 PM
class Solution {
    int prevState = 0;
    public void dfs(int[][] image, int sr, int sc, int color, boolean[][] visited){
        int m = image.length;
        int n = image[0].length;

        if(sr < 0 || sr >= m || sc < 0 || sc >= n) return;

        if(image[sr][sc] != prevState || visited[sr][sc]) return;

        visited[sr][sc] = true;

        image[sr][sc] = color;

        dfs(image, sr + 1, sc, color, visited);
        dfs(image, sr - 1, sc, color, visited);
        dfs(image, sr, sc + 1, color, visited);
        dfs(image, sr, sc - 1, color, visited);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        boolean[][] visited = new boolean[m][n];

        prevState = image[sr][sc];

        dfs(image, sr, sc, color, visited);

        return image;
    }
}