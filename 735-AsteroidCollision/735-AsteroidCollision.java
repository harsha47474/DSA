// Last updated: 11/30/2026, 7:11:51 PM
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st = new ArrayDeque<>();

        for (int asteroid : asteroids) {
            boolean alive = true;
            while (!st.isEmpty() && asteroid < 0 && st.peek() > 0) {
                if (st.peek() < Math.abs(asteroid)) {
                    st.pop();
                    continue;
                } else if (st.peek() == Math.abs(asteroid))
                    st.pop();
                alive = false;
                break;
            }

            if (alive) {
                st.push(asteroid);
            }
        }

        int[] result = new int[st.size()];
        for (int i = st.size() - 1; i >= 0; --i) {
            result[i] = st.pop();
        }

        return result;
    }
}