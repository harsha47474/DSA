// Last updated: 12/29/2026, 1:20:03 PM
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int[][] ans = new int[m][n];
        Queue<int[]> q = new LinkedList<>();

        int ones = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 0) {
                    ans[i][j] = 0;
                    q.offer(new int[] { i, j });
                } else {
                    ones++;
                }
            }
        }

        if(ones == 0) return ans;

        int[][] directions = { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
        int level = 0;

        while(!q.isEmpty()){
            int N = q.size();

            while(N-- > 0){
                int[] curr = q.poll();
                int i = curr[0];
                int j = curr[1];

                for(int[] dir: directions){
                    int new_i = i + dir[0];
                    int new_j = j + dir[1];

                    if(new_i >= 0 && new_i < m && new_j >= 0 && new_j < n && mat[new_i][new_j] == 1){
                        ans[new_i][new_j] = level + 1;
                        mat[new_i][new_j] = 0;
                        q.offer(new int[]{new_i, new_j});
                    }
                }
            }
            level++;
        }

        return ans;
    }
}