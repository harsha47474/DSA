// Last updated: 12/31/2026, 3:55:40 PM
class Solution {

    public boolean checkIndependency(int[][] graph, int curr, int[] color, int currColor) {
        color[curr] = currColor;

        for (int neighbour : graph[curr]) {
            if (color[neighbour] == currColor)
                return false;
            if (color[neighbour] == 0) {
                if (!checkIndependency(graph, neighbour, color, currColor == 1 ? -1 : 1))
                    return false;
            }
        }

        return true;
    }

    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];

        for(int i = 0; i < n; i++) {
            if(color[i] == 0) {
                if(!checkIndependency(graph, i, color, 1)) return false;
            }
        }

        return true;
    }
}