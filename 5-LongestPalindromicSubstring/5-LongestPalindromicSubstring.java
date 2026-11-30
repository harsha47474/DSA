// Last updated: 11/30/2026, 7:16:10 PM
class Solution {
    public String longestPalindrome(String s) {

        //----------------------Approach 1 (O(n3)) -----------------
        // StringBuilder sb = new StringBuilder();

        // for (int i = 0; i < s.length(); i++) {
        //     for (int j = i; j < s.length(); j++) {
        //         String originalSub = s.substring(i, j + 1);
        //         StringBuilder temp = new StringBuilder(originalSub);
        //         String reversedSub = temp.reverse().toString();

        //         if (originalSub.equals(reversedSub)) {
        //             if (sb.length() < originalSub.length()) {
        //                 sb.setLength(0); 
        //                 sb.append(originalSub);
        //             }
        //         }
        //     }
        // }
        // return sb.toString();

        //----------------- Approach 2 (O(n2)) -----------------
        int start = 0 , end = 0;
        if(s.length()<2 || s==null) return s;
        for(int i=0;i<s.length();i++){
            int len1 = expandCenter(s,i,i);
            int len2 = expandCenter(s,i,i+1);

            int len = Math.max(len1,len2);

            if(len>end-start+1){
                start = i-(len-1)/2;
                end = i+len/2;
            }
        }
        return s.substring(start,end+1);
    }
    private int expandCenter(String s , int left , int right){
        while(left>=0 && right<s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
}
