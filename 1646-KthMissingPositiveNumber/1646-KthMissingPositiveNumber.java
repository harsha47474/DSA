// Last updated: 11/30/2026, 7:10:18 PM
class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int right = n-1;
        int sum=0;
        while(left<=right){
            int mid = left+(right-left)/2;
            int missing = arr[mid] -(mid+1);

            if(missing<k){
                left=mid+1;
            }else{
                right = mid-1;
            }
        }
        return left+k;
    }
}