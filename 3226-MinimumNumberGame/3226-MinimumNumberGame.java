// Last updated: 11/30/2026, 7:08:53 PM
class Solution {
    public int[] numberGame(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        for(int i=1; i<n; i=i+2){
            int temp = nums[i-1];
            nums[i-1] = nums[i];
            nums[i] = temp;
        }
        return nums;
    }
}