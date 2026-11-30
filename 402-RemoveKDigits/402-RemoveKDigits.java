// Last updated: 11/30/2026, 7:12:30 PM
class Solution {
    public String removeKdigits(String num, int k) {
        if (num.length() == k) {
            return "0";
        }
        Deque<Character> st = new ArrayDeque<>();
        
        for (int i = 0; i < num.length(); i++) {
            char curr = num.charAt(i);
            while (!st.isEmpty() && k > 0 && st.peek() > curr) {
                st.pop();
                k--;
            }
            st.push(curr);
        }
        
        while (k > 0) {
            st.pop();
            k--;
        }

        StringBuilder result = new StringBuilder();
        while (!st.isEmpty()) {
            result.append(st.pop());
        }
        
        result.reverse();
        
        int nonZeroIndex = 0;
        while (nonZeroIndex < result.length() && result.charAt(nonZeroIndex) == '0') {
            nonZeroIndex++;
        }
        
        String finalAns = result.substring(nonZeroIndex);
        
        return finalAns.isEmpty() ? "0" : finalAns;
    }
}
