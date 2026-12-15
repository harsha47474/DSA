// Last updated: 12/15/2026, 6:09:12 PM
class Solution {

    public boolean canDistribute(int[] position, int force, int m) {
        int n = position.length;

        int ballsDistributed = 1;
        int lastPlacedPosition = position[0];

        for(int i=1; i<n; i++){
            int currPosition = position[i];

            if(currPosition - lastPlacedPosition >= force){
                ballsDistributed++;
                lastPlacedPosition = currPosition;
            }

            if(ballsDistributed == m) return true;
        }

        return false;
    }

    public int maxDistance(int[] position, int m) {
        int n = position.length;
        Arrays.sort(position);

        int maxForce = position[n-1] - position[0];

        if(m == 2) return maxForce;

        int low = 0;
        int high = maxForce;

        int ans = 0;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(canDistribute(position, mid, m)){
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}