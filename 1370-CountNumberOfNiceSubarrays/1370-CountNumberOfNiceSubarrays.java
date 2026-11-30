// Last updated: 11/30/2026, 7:10:44 PM
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        int prefixEven = 0;
        int left = 0;
        int temp = 0;

        for (int right = 0; right < n; right++) {
            if (nums[right] % 2 == 1)
                temp++;

            while (left < right && ((nums[left] % 2 == 0) || (temp > k))) {
                if (nums[left] % 2 == 1){
                    prefixEven = 0;
                    temp--;
                }
                else prefixEven++;
                left++;
            }

            if (temp == k)
                count += prefixEven + 1;
        }

        return count;
    }
}