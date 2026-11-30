// Last updated: 11/30/2026, 7:16:12 PM
class Solution {
    public int lengthOfLongestSubstring(String s) {
        // OPTIMAL APPROACH - HashMap and Sliding window

        int n = s.length();
        int maxLen = 0;
        int l = 0;
        int r = 0;
        int[] hash = new int[256];

        for(int i=0; i<hash.length; i++){
            hash[i] = -1;
        }

        while (r < n) {
            char c = s.charAt(r);
            if (hash[c] != -1) {
                if(hash[c] >= l){
                    l = hash[c] + 1;
                }
            }
            int length = r - l + 1;
            maxLen = Math.max(maxLen, length);
            hash[c] = r;
            r++;
        }
        return maxLen;
    }
}