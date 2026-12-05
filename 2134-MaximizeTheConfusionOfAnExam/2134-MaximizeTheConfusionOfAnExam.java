// Last updated: 12/5/2026, 7:18:14 PM
class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int n = answerKey.length();
        int l = 0;
        int[] hash = new int[2]; // 0: true, 1: false
        int maxFreq = 0;
        int maxLen = 0;

        for(int r=0; r<n; r++){
            char ch = answerKey.charAt(r);
            if(ch == 'T') {
                hash[0]++;
                maxFreq = Math.max(maxFreq, hash[0]);
            }
            else{
                hash[1]++;
                maxFreq = Math.max(maxFreq, hash[1]);
            }

            while((r-l+1) - maxFreq > k){
                char ch1 = answerKey.charAt(l);
                if(ch1 == 'T') hash[0]--;
                else hash[1]--;
                l++;
            }
            
            maxLen = Math.max(maxLen, r-l+1);
        }

        return maxLen;
    }
}