// Last updated: 11/30/2026, 7:11:45 PM
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int n = letters.length;
        int low = 0;
        int high = n-1;
        char result = ' ';

        while(low <= high){
            int mid = low + (high - low)/2;
            if(letters[mid] <= target){
                low = mid + 1;
            }else {
                result = letters[mid];
                high = mid - 1;
            }
        }

        return result == ' ' ? letters[0] : result;
    }
}