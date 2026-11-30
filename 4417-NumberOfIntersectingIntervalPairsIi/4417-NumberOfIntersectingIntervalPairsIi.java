// Last updated: 11/30/2026, 7:07:57 PM
class Solution {
    public long countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;
        
        int[] starts = new int[n];
        int[] ends = new int[n];

        for(int i = 0; i<n; i++){
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int active = 0;
        int start = 0;
        int end = 0;
        long pairs = 0;

        while(start < n){
            if(starts[start] <= ends[end]){
                pairs += active;
                active++;
                start++;
            } else {
                active--;
                end++;
            }
        }

        return pairs;
    }
}