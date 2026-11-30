// Last updated: 11/30/2026, 7:09:02 PM
class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int rem = purchaseAmount % 10;
        if(rem < 5){
            return 100 - (purchaseAmount-rem);
        }else{
            return 100 - (purchaseAmount+(10-rem));
        }
    }
}