// Last updated: 11/30/2026, 7:08:54 PM
class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        int n = nums.length;
        int left = 0;
        int maxLen = 0;
        
        for(int right = 0; right < n; right++){
            freqMap.put(nums[right], freqMap.getOrDefault(nums[right], 0)+1);
            while(freqMap.get(nums[right]) > k){
                int l = nums[left];
                freqMap.put(l, freqMap.get(l) - 1);
                left++;
            }

            int currLen = right - left + 1;
            maxLen = Math.max(maxLen, currLen);
        }

        return maxLen;
    }
}