// Last updated: 11/30/2026, 7:14:56 PM
class Solution {
    public String minWindow(String s, String t) {
        int[] hash = new int[256];
        int l = 0;
        int r = 0;
        int minLength = Integer.MAX_VALUE;
        int sIndex = -1;
        int count = 0;

        for(int i=0; i<t.length(); i++){
            char ch = t.charAt(i);
            hash[ch]++;
        }

        while(r < s.length()){
            char chR = s.charAt(r);
            if(hash[chR]>0){
                count++;
            }
            hash[chR]--;

            while(count == t.length()){
                if(r-l+1 < minLength){
                    minLength = r-l+1;
                    sIndex = l;
                }
                
                char chL = s.charAt(l);
                hash[chL]++;
                if(hash[chL]>0) count--;
                l++;
            }
            r++;
        }

        return sIndex == -1 ? "" : s.substring(sIndex, sIndex + minLength);
    }
}