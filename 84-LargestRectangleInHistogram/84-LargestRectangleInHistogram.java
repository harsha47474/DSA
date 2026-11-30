// Last updated: 11/30/2026, 7:14:47 PM
class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Deque<Integer> st = new ArrayDeque<>();
        int maxArea = 0;
        for(int i=0; i<n; i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                int element = heights[st.pop()];
                int nse = i;
                int pse = st.isEmpty() ? -1: st.peek();
                maxArea = Math.max(maxArea, element * (nse - pse - 1));
            }
            st.push(i);
        }

        while(!st.isEmpty()){
            int element = heights[st.pop()];
            int nse = n;
            int pse = st.isEmpty() ? -1: st.peek();
            maxArea = Math.max(maxArea, element * (nse - pse - 1));
        }

        return maxArea;
    }
}