// Last updated: 11/30/2026, 7:08:00 PM
class Solution {
    public int countRotations(String s, int k) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        int ans = 0;
        
        for(int i=0; i<n; i++){
            StringBuilder temp = new StringBuilder();
            temp.append(sb.substring(1, n)).append(sb.substring(0, 1));
            int score = 0;
            
            for(int j=0; j<n-1; j++){
                if(temp.charAt(j) == (temp.charAt(j+1))) score++;
            }

            if(score == k) ans++;
            sb = temp;
        }

        return ans;
    }
}