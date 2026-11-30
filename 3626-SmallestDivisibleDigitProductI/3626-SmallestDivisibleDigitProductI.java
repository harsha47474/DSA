// Last updated: 11/30/2026, 7:08:44 PM
class Solution {
    public int smallestNumber(int n, int t) {
        int tempN = n;

        while(true){
            int temp = tempN;
            int product = 1;
            while(temp != 0){
                product *= temp % 10;
                temp = temp / 10;
            }

            if(product % t == 0) return tempN;
            tempN++;
        }
    }
}