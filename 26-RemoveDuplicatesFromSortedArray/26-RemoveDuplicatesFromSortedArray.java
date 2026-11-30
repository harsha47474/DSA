// Last updated: 11/30/2026, 7:15:43 PM
class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int mark1 = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[mark1] = nums[i];
                mark1++;
            }
        }
        return mark1;
    }
}