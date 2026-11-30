// Last updated: 11/30/2026, 7:11:39 PM
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()){
            return false;
        }

        String newString = s+s;
        if(newString.contains(goal)){
            return true;
        }
        return false;
    }
}