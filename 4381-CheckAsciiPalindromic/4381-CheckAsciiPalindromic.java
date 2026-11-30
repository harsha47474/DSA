// Last updated: 11/30/2026, 7:08:07 PM
class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder binRep = new StringBuilder();
        for(char ch: s.toCharArray()){
            int ascVal = (int) ch;
            StringBuilder sb = new StringBuilder();
            while(ascVal!=0){
                sb.insert(0,ascVal%2);
                ascVal = ascVal/2;
            }
            sb.insert(0, 0);
            binRep.append(sb);
        }
        String original = binRep.toString();
        return original.equals(binRep.reverse().toString());
    }
}