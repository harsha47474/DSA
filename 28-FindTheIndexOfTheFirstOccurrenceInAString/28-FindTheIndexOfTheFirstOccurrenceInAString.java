// Last updated: 11/30/2026, 7:15:40 PM
class Solution {
    public int strStr(String haystack, String needle) {
        int n = needle.length();
        int m = haystack.length();
        if(n>m){
            return -1;
        }
        for(int i=0;i<=m-n;i++){
            if(haystack.substring(i,i+n).equals(needle)){
                return i;
            }

        }
        return -1;
    }
}