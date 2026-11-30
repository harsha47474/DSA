// Last updated: 11/30/2026, 7:10:56 PM
class Solution {
public:
    vector<int> distributeCandies(int candies, int n) {
        vector<int> res(n);
        for (int i = 0; candies > 0; ++i) {
            res[i % n] += min(candies, i + 1);
            candies -= i + 1;
        }
        return res;
    }
};