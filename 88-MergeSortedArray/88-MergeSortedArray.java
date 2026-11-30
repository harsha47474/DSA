// Last updated: 11/30/2026, 7:14:42 PM
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int k = n+m;
        int l =k-1;
        int i=m-1;
        int j=n-1;
        if(m==0){
            for (int x = 0; x < n; x++) {
                nums1[x] = nums2[x];
            }
            return; 
        }else{
            while( i>=0 && j>=0){
                if(nums1[i]<nums2[j]){
                    nums1[l] =nums2[j];
                    j--;
                }else{
                    nums1[l] = nums1[i];
                    i--;
                }
                l--;
            }
        }
        while(j >= 0) {
            nums1[l] = nums2[j];
            j--;
            l--;
        }

        // for(int i=0;i<n;i++){
        //     nums1[i+m] = nums2[i];
        // }
        // for(int turn =0; turn<k;turn++){
        //     for(int j=0;j<k-1-turn;j++){
        //         while(nums1[j]>nums1[j+1]){
        //             int temp = nums1[j];
        //             nums1[j] = nums1[j+1];
        //             nums1[j+1] = temp;
        //         }
        //     }
        // }
    }
}