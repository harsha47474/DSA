// Last updated: 11/30/2026, 7:10:06 PM
class Solution {
    public boolean checkOnesSegment(String s) {
        int n= s.length();
        for(int i=0;i<n-1;i++){
            if(s.charAt(i)=='0' && s.charAt(i+1)=='1'){
                return false;
            }
        }
        return true;
    }
}