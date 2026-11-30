// Last updated: 11/30/2026, 7:12:12 PM
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Deque<Integer> st = new ArrayDeque<>();
        int lN2 = nums2.length;
        int lN1 = nums1.length;

        for (int i = lN2 - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums2[i] >= st.peek())
                st.pop();
            if (st.isEmpty()) {
                map.put(nums2[i], -1);
            } else {
                map.put(nums2[i], st.peek());
            }
            st.push(nums2[i]);
        }

        int[] nge = new int[lN1];
        // traversing through nums1
        for (int i = 0; i < lN1; i++) {
            nge[i] = map.get(nums1[i]);
        }

        return nge;
    }
}