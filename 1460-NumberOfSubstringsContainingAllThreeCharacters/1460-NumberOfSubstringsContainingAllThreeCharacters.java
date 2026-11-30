// Last updated: 11/30/2026, 7:10:34 PM
class Solution {
    public int numberOfSubstrings(String s) {
        int a = 0;
        int b = 0;
        int c = 0;
        int n = s.length();
        int left = 0;
        int right = 0;
        int count = 0;

        for (right = 0; right < n; right++) {
            char ch = s.charAt(right);
            if(ch == 'a') a++;
            else if(ch == 'b') b++;
            else c++;

            while(a>0 && b>0 && c>0){
                count+= n - right;

                char chL = s.charAt(left);
                if(chL == 'a') a--;
                else if(chL == 'b') b--;
                else c--;

                left++;
            }
        }

        return count;
    }
}