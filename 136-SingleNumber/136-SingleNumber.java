// Last updated: 11/30/2026, 7:13:58 PM
class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;
        for(int num: nums) ans ^= num;
        return ans;
    }
}