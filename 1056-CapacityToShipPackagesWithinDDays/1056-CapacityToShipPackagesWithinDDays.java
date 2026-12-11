// Last updated: 12/11/2026, 10:38:28 AM
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int n = weights.length;
        int limit = 0;
        int max = Integer.MIN_VALUE;
        for(int num: weights){
            limit += num;
            max = Math.max(max, num);
        }

        int lo = max;
        int ro = limit;
        int minDays = 0;

        while(lo <= ro){
            int mid = lo + (ro - lo) / 2;

            int sum = 0;
            int daysCount = 1;
            for(int i=0; i<n; i++){
                if(sum + weights[i] > mid) {
                    sum = 0;
                    daysCount++;
                }
                sum += weights[i];
            }

            if(daysCount <= days){
                minDays = mid;
                ro = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return minDays;
    }
}