// Last updated: 11/30/2026, 7:12:28 PM
class Solution {
    public int longestPalindrome(String s) {
        Map<Character, Integer> m = new HashMap<>();
        for (char ch : s.toCharArray()) {
            m.put(ch, m.getOrDefault(ch, 0) + 1);
        }

        Boolean odd = false;
        int ans = 0;
        for (Character ch : m.keySet()) {
            if (m.get(ch) % 2 == 0) {
                ans+=m.get(ch);
            } else {
                ans+=m.get(ch) - 1;
                odd = true;
            }
        }

        return odd ? ans + 1 : ans;
    }
}