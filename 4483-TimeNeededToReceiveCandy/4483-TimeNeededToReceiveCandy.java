// Last updated: 12/7/2026, 10:44:48 PM
class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int iter = -5;
        numChildren = numChildren + 1;

        while(numChildren > 0){
            iter+=5;
            if(numAdults < 4){
                int candy = 12 - numAdults;
                numChildren -= candy;
                numAdults = 0;
            } else {
                numChildren -= 8;
                numAdults -= 4;
            }
        }
        return iter == -5 ? 0: iter;
    }
}