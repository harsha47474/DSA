// Last updated: 11/30/2026, 7:16:04 PM
class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int maxAmount = 0;
        int left = 0;
        int right = n-1;

        while(left<right){
            // area logic
            int waterAmount = (right-left) * Math.min(height[left] , height[right]);
            if(maxAmount<waterAmount){
                maxAmount = waterAmount;
            }
            if(height[left]<=height[right]){
                left++;
            }else{
                right --;
            }
        }
        return maxAmount;
    }
}