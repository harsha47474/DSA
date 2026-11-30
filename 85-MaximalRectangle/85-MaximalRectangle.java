// Last updated: 11/30/2026, 7:14:44 PM
class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[] height = new int[m];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] == '1')
                    height[j] += 1;
                else
                    height[j] = 0;
            }
            int[] nse = findNSE(height);
            int[] psee = findPSEE(height);

            for (int k = 0; k < height.length; k++) {
                int left = psee[k];
                int right = nse[k];

                maxArea = Math.max(((right - left - 1) * height[k]), maxArea);
            }
        }
        return maxArea;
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
}