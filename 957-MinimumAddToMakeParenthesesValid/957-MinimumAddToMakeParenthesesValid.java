// Last updated: 11/30/2026, 7:11:16 PM
class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int req = 0;
        
        for(char ch: s.toCharArray()){
            if(ch == '(') open++;
            else {
                if(open > 0) open--;
                else req++;
            }
        }

        return req + open;
    }
}