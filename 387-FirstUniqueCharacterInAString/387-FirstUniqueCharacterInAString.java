// Last updated: 11/30/2026, 7:12:31 PM
class Solution {
    public int firstUniqChar(String s) {
        int[] hash = new int[26];
        int n = s.length();
        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            hash[ch - 'a']++;
        }

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            if(hash[ch - 'a'] == 1) return i;
        }

        return -1;
    }
}