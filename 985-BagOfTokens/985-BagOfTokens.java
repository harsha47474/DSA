// Last updated: 11/30/2026, 7:11:10 PM
class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int n = tokens.length;
        int left = 0;
        int right = n-1;
        int score = 0;

        if(n == 0 || tokens[0] > power){
            return 0;
        }

        while(left<=right){
            if(tokens[left]<=power){
                score++;
                power -= tokens[left];
                left++;
            }else if(score > 0 && tokens[left] > power && left<right){
                score--;
                power+= tokens[right];
                right--;
            }else{
                break;
            }
        }

        return score;
    }
}