// Last updated: 12/2/2026, 2:13:40 PM
class Solution {
    public long continuousSubarrays(int[] nums) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        long ans = 0;
        int l = 0;
        for (int r = 0; r < nums.length; r++) {
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while (map.lastKey() - map.firstKey() > 2) {
                int leftVal = nums[l];
                int count = map.get(leftVal);
                
                if (count == 1) {
                    map.remove(leftVal);
                } else {
                    map.put(leftVal, count - 1);
                }
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}