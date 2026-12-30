// Last updated: 12/30/2026, 10:24:38 AM
class Coord {
    int x;
    int y;

    public Coord(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;

        int[][] height = new int[m][n]; // height matrix (ans)


        Queue<Coord> q = new LinkedList<>(); // hold the coordinates data type (x, y)


        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}}; // north east west south directions
        int level = 0; // tracking the levels of bfs traversal



        for (int i = 0; i < m; i++) {
            // store the source root of bfs
            for (int j = 0; j < n; j++) {
                if(isWater[i][j] == 1) {
                    height[i][j] = 0;
                    q.offer(new Coord(i, j));
                }
            }
        }

        // bfs
        while (!q.isEmpty()) {
            int N = q.size();

            while (N-- > 0) {
                Coord curr = q.poll();
                int x = curr.x;
                int y = curr.y;

                for (int[] dir: directions) {
                    int new_x = x + dir[0];
                    int new_y = y + dir[1];

                    if (new_x >= 0 && new_x < m && new_y >= 0 && new_y < n && isWater[new_x][new_y] == 0 && height[new_x][new_y] == 0) {
                        height[new_x][new_y] = level + 1;
                        q.offer(new Coord(new_x, new_y));
                    }
                }
            }
            level++;
        }
        
        return height;
    }
}