// Last updated: 12/1/2026, 3:50:31 PM
class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;
        TreeMap<Integer, Integer> mp = new TreeMap<>();
        int ans = 0;
        
        int l = 0;
        for(int r = 0; r < n; r++){
            mp.put(nums[r], mp.getOrDefault(nums[r], 0) + 1);

            int diff = mp.lastEntry().getKey() - mp.firstEntry().getKey();

            while(diff > limit){
                l++;
                int count = mp.get(nums[l-1]);

                if(count - 1 == 0) mp.remove(nums[l-1]);
                else mp.put(nums[l-1], mp.get(nums[l-1])-1);
                diff = mp.lastEntry().getKey() - mp.firstEntry().getKey();
            }
            ans = Math.max(ans, r-l+1);
        }

        return ans;
    }
}