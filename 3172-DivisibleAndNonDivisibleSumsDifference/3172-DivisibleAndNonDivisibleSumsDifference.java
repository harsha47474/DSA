// Last updated: 11/30/2026, 7:08:56 PM
class Solution {
    public int differenceOfSums(int n, int m) {
        int totalSum = n*(n+1) / 2;

        int smaller = n / m;

        int num1 = m * smaller * (smaller + 1) /2;
        int num2 = totalSum - num1;

        return num2 - num1;
    }
}