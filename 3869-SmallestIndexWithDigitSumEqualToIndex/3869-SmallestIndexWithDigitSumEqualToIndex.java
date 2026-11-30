// Last updated: 11/30/2026, 7:08:41 PM
class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0; i<nums.length; i++){
            int sum = 0;
            int num = nums[i];
            while(num != 0){
                sum += num % 10;
                num = num/10;
            }
            if (sum == i)
                return i;
        }
        return -1;
    }
}