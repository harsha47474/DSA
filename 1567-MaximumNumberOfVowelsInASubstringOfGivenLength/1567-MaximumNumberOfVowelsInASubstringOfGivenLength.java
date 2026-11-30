// Last updated: 11/30/2026, 7:10:27 PM
class Solution {
    public int maxVowels(String s, int k) {
        int left = 0;
        int right = 0;
        int n = s.length();
        int maxCount = 0;
        int count = 0;

        while(right < n){
            char ch = s.charAt(right);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch =='o' || ch == 'u'){
                count++;
            }

            while(right - left + 1 > k){
                char chL = s.charAt(left);
                if(chL == 'a' || chL == 'e' || chL == 'i' || chL =='o' || chL == 'u'){
                    count--;
                }
                left++;
            }

            maxCount = Math.max(count, maxCount);
            right++;
        }

        return maxCount;
    }
}