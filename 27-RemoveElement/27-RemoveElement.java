// Last updated: 11/30/2026, 7:15:42 PM
class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        int k=0;                    
        for(int i=0;i<n;i++){
            if(nums[i] != val){
                int temp = nums[k];
                nums[k] = nums[i];
                nums[i] = temp;
                k++;
            }
        }
        return k;
    }
}