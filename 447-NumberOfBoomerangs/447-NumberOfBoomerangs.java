// Last updated: 12/7/2026, 10:48:20 PM
class Solution {
    public int numberOfBoomerangs(int[][] points) {
        int n = points.length;
        HashMap<Integer, Integer> distFreq = new HashMap<>();
        int boomerangs = 0;

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i == j) continue;
                int dist = getDistance(points[i], points[j]);
                
                distFreq.put(dist, distFreq.getOrDefault(dist, 0) + 1);
            }

            for(int val: distFreq.values()){
                boomerangs += val*(val-1);
            }
            distFreq.clear();
        }

        return boomerangs;
    }
    private int getDistance(int[] a, int[] b){
        int da = b[0] - a[0];
        int db = b[1] - a[1];

        return da*da + db*db;
    }
}