// Last updated: 12/11/2026, 10:00:39 AM
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int lo = 0;
        int ro = n - 1;

        while(lo <= ro){
            int mid = lo + (ro - lo) / 2;
            int num = arr[mid];

            if(mid > 0 && (arr[mid - 1] < num && num > arr[mid + 1])){
                return mid;
            } else if(mid > 0 && arr[mid - 1] > num){
                ro = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return -1;
    }
}