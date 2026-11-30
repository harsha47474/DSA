// Last updated: 11/30/2026, 7:11:38 PM
class Solution {
    public int scoreOfParentheses(String s) {
        int n = s.length();
        int score = 0;
        int depth = 0;
        for(int i=0; i<n; i++){
            if(s.charAt(i) == '('){
                depth++;
            } else {
                depth--;
                if(s.charAt(i-1) == '('){
                    score += 1<<depth;
                }
            }
        }

        return score;
    }
}