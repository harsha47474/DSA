// Last updated: 11/30/2026, 7:16:06 PM
class Solution {
    public boolean isPalindrome(int x) {
        int reverseNum = 0;
        int originalNum = x;

        if(x<0){
            return false;
        }

        while(x!=0){
            int lastDigit = x%10;
            reverseNum = reverseNum*10 + lastDigit;
            x = x/10;
        }
        if(reverseNum == originalNum){
            return true;
        }else{
            return false;
        }
    }
}