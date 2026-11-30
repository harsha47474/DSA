// Last updated: 11/30/2026, 7:10:30 PM
class Solution {
    public int maxProduct(int[] nums) {
        int max1 = 1;
        int max2 = 1;

        for(int num : nums){
            if(max1 <= num){
                max2 = max1;
                max1 = num;
            }
            else if(max2 <= num){
                max2 = num;
            }
        }

        return (max1 - 1) * (max2 - 1);
    }
}