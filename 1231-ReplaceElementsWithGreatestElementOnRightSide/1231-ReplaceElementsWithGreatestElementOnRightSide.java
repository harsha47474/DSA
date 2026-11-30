// Last updated: 11/30/2026, 7:10:50 PM
class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        ans[n - 1] = -1;
        int maxElem = -1;

        for (int i = n-1; i > 0; i--) {
            if(arr[i] > maxElem) maxElem = arr[i];
            ans[i-1] = maxElem; 
        }
        return ans;
    }
}