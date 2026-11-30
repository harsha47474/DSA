// Last updated: 11/30/2026, 7:11:19 PM
class Solution {
    public int sumSubarrayMins(int[] arr) { 
        int[] nse = findNSE(arr); 
        int[] pse = findPSEE(arr); 
        int n = arr.length; 
        long total = 0; 
        int mod = 1000000007; 

        for(int i = 0; i < n; i++){ 
            long left = i - pse[i]; 
            long right = nse[i] - i; 
            long count = (left * right) % mod;
            total = (total + (count * arr[i]) % mod) % mod; 
        } 
        return (int) total; 
    } 

    private static int[] findNSE(int[] arr){
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] nsi = new int[n];

        for(int i=n-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]) st.pop();
            if(st.isEmpty()) nsi[i] = n;
            else nsi[i] = st.peek();
            st.push(i);
        }

        return nsi;
    }
    private static int[] findPSEE(int[] arr){
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] psi = new int[n];

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]) st.pop();
            if(st.isEmpty()) psi[i] = -1;
            else psi[i] = st.peek();
            st.push(i);
        }

        return psi;
    }
}