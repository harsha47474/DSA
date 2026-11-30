// Last updated: 11/30/2026, 7:14:58 PM
class Solution {
    public void sortColors(int[] nums) {
        // OPTIMAL SOLUTION - USING DNF ALGORITHM
        int left = 0;
        int mid = 0;
        int high = nums.length - 1;

        // iterating the three pointers and swapping mid with left when 0 while with high when 2
        while (mid <= high) {
            if (nums[mid] == 0) {
                int temp = nums[mid];
                nums[mid] = nums[left];
                nums[left] = temp;
                left++;
                mid++;
            } else if (nums[mid] == 1)
                mid++;
            else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
}