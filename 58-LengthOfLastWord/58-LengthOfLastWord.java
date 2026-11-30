// Last updated: 11/30/2026, 7:15:11 PM
class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        int length = 0;

        for (int i = s.length() - 1; i >= 0 && s.charAt(i) != ' '; i--) {
            length++;
        }
        return length;
    }
}
