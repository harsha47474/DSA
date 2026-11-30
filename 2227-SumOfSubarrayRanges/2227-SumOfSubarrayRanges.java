// Last updated: 11/30/2026, 7:09:46 PM
class Solution {
    public long subArrayRanges(int[] arr) {
        int[] nse = findNSE(arr); // Next Smaller Element
        int[] pse = findPSEE(arr); // Previous Smaller Equal Element
        int[] pge = findPGEE(arr); // Previous Greater Equal Element
        int[] nge = findNGE(arr); // Next Greater Element
        
        int n = arr.length;
        long minSum = 0;
        long maxSum = 0;

        // Calculate sum of minimums without modulo
        for (int i = 0; i < n; i++) {
            long left = i - pse[i];
            long right = nse[i] - i;
            long count = left * right;
            minSum += count * arr[i];
        }

        // Calculate sum of maximums without modulo
        for (int i = 0; i < n; i++) {
            long left = i - pge[i];
            long right = nge[i] - i;
            long count = left * right;
            maxSum += count * arr[i];
        }

        // Return the exact long precision difference
        return maxSum - minSum;
    }

    private static int[] findNSE(int[] arr) {
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] nsi = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i])
                st.pop();
            if (st.isEmpty())
                nsi[i] = n;
            else
                nsi[i] = st.peek();
            st.push(i);
        }

        return nsi;
    }

    private static int[] findNGE(int[] arr) {
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] ngi = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i])
                st.pop();
            if (st.isEmpty())
                ngi[i] = n;
            else
                ngi[i] = st.peek();
            st.push(i);
        }

        return ngi;
    }

    private static int[] findPSEE(int[] arr) {
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] psi = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i])
                st.pop();
            if (st.isEmpty())
                psi[i] = -1;
            else
                psi[i] = st.peek();
            st.push(i);
        }

        return psi;
    }

    private static int[] findPGEE(int[] arr) {
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        int[] pgi = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i])
                st.pop();
            if (st.isEmpty())
                pgi[i] = -1;
            else
                pgi[i] = st.peek();
            st.push(i);
        }

        return pgi;
    }
}