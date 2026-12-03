// Last updated: 12/3/2026, 7:38:59 PM
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] hashS = new int[26];
        int[] hashT = new int[26];

        for(int i=0; i<s.length(); i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            hashS[ch1 - 'a']++;
            hashT[ch2 - 'a']++;
        }

        for(int i=0; i<hashS.length; i++){
            if(hashS[i] != hashT[i]) return false;
        }

        return true;
    }
}