// Last updated: 11/30/2026, 7:11:48 PM
import java.util.ArrayDeque;
import java.util.Deque;

class Solution { 
    public int[] dailyTemperatures(int[] temperatures) { 
        Deque<Integer> st = new ArrayDeque<>(); 
        int n = temperatures.length; 
        int[] ans = new int[n]; 
        
        for (int i = 0; i < n; i++) { 
            while (!st.isEmpty() && temperatures[st.peek()] < temperatures[i]) { 
                ans[st.peek()] = i - st.pop(); 
            } 
            st.push(i); 
        } 
        return ans; 
    } 
}
