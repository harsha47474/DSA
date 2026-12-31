// Last updated: 12/31/2026, 4:01:47 PM
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {

            if (color[i] != 0) continue;

            q.offer(i);
            color[i] = 1;

            while (!q.isEmpty()) {
                int curr = q.poll();
                int currColor = color[curr];
                int newColor = currColor == 1 ? -1 : 1;

                for (int neighbour : graph[curr]) {

                    if (color[neighbour] == currColor)
                        return false;

                    if (color[neighbour] == 0) {
                        q.offer(neighbour);
                        color[neighbour] = newColor;
                    }
                }
            }
        }

        return true;
    }
}