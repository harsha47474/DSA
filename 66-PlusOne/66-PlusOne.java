// Last updated: 11/30/2026, 7:15:07 PM
class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length-1;
        int auxArray[]= new int[n + 2];

        for(int i=n;i>=0;i--){
            int carry=1;
            if(digits[i]<9){
                digits[i] = digits[i] + 1;
                return digits;
            }
            else{
                if((digits[i]+1) == 10){
                    if(i==0){
                        auxArray[0] =1;
                        return auxArray;
                    }
                    digits[i] = 0;
                }
            }
        }
        return digits;
    }
}