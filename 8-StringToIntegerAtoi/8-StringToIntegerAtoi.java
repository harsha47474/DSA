// Last updated: 11/30/2026, 7:16:07 PM
class Solution {
    public int myAtoi(String s) {
        if (s == null || s.length() == 0)
            return 0;
        int res = 0;
        int n = s.length();
        int idx = 0;

        while (idx < s.length() && s.charAt(idx) == ' ') {
            idx++;
        }
        if (idx == s.length())
            return 0;

        int sign = 1;
        if (s.charAt(idx) == '-' || s.charAt(idx) == '+') {
            sign = s.charAt(idx) == '-' ? -1 : 1;
            idx++;
        }

        res += helper(idx, s, n, 0, sign);
        return res;
    }

    private long helper(int i, String s, int n, long output, int sign) {
        if (i == n) {
            if (sign == -1) {
                return output * sign;
            } else {
                return output * sign;
            }
        }

        if (!Character.isDigit(s.charAt(i)))
            if (sign == -1) {
                return output * sign;
            } else {
                return output * sign;
            }
        else {
            int digit = s.charAt(i) - '0';
            output = output * 10 + digit;

            if (sign == -1 && -output < Integer.MIN_VALUE)
                return Integer.MIN_VALUE;
            if (sign == 1 && output > Integer.MAX_VALUE)
                return Integer.MAX_VALUE;
        }

        return helper(i + 1, s, n, output, sign);
    }
}