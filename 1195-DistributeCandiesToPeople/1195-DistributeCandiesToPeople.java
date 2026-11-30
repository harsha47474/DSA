// Last updated: 11/30/2026, 7:10:52 PM
class Solution {
    public int[] distributeCandies(int candies, int n) {
        int[] res = new int[n];
        for (int i = 0; candies > 0; ++i) {
            res[i % n] += Math.min(candies, i + 1);
            candies -= i + 1;
        }
        return res;
    }
}