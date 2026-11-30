// Last updated: 11/30/2026, 7:08:09 PM
class Solution {
    public int longestSubarray(int[] nums, int k) {
        int maxLen = 0;
        for(int i=0; i<nums.length; i++){
            long sum = 0;
            boolean seen[] = new boolean[k];
            for(int j=i;j<nums.length; j++){
                sum += nums[j];

                int remd = (int)((2L * nums[j]) % k);
                if(remd < 0) remd+=k;
                seen[remd] = true;

                int sumRemd = (int)(sum % k);
                if(sumRemd < 0) sumRemd += k;

                if(sumRemd == 0){
                    maxLen = Math.max(maxLen, j-i+1);
                } else if(seen[sumRemd]){
                    maxLen = Math.max(maxLen, j-i+1);
                }
            }
        }

        return maxLen;
    }
}