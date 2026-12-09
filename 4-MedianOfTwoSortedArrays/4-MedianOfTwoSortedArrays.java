// Last updated: 12/9/2026, 9:39:26 PM
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
         if(nums1.length > nums2.length){
            return findMedianSortedArrays(nums2, nums1);
         }

         int lo = 0;
         int ro = nums1.length;

         while(lo <= ro){
            int px = lo + (ro - lo) / 2;
            int py = (m + n + 1) / 2 - px;

            int x1 = (px == 0) ? Integer.MIN_VALUE : nums1[px-1];
            int x2 = (py == 0) ? Integer.MIN_VALUE : nums2[py-1];

            int x3 = (px == m) ? Integer.MAX_VALUE : nums1[px];
            int x4 = (py == n) ? Integer.MAX_VALUE : nums2[py];

            if(x4 >= x1 && x3 >= x2){
                if((m + n) % 2 == 1){
                    return Math.max(x1, x2);
                } else {
                    return (Math.max(x1, x2) + Math.min(x3, x4)) / 2.0;
                }
            } else if (x2 > x3) lo = px + 1;
            else ro = px - 1;
         }

         return -1;
    }
}