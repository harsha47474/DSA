// Last updated: 12/19/2026, 11:33:09 AM
class Solution {
    public boolean isPossibleDivide(int[] nums, int groupSize) {
        int n = nums.length;
        if (n % groupSize != 0) {
            return false;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int card : nums) {
            map.put(card, map.getOrDefault(card, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int card : map.keySet()) {
            pq.offer(card);
        }

        Queue<Integer> q = new ArrayDeque<>();
        int i = 0;
        int prevNum = -1;

        while (!pq.isEmpty()) {
            int num = pq.poll();

            if (prevNum != -1 && prevNum + 1 != num)
                return false;

            if (map.get(num) > 1) {
                q.offer(num);
                map.put(num, map.get(num) - 1);
            } else {
                map.remove(num);
            }
            prevNum = num;
            i++;

            if(i == groupSize) {
                while(!q.isEmpty()) {
                    pq.offer(q.poll());
                }

                i = 0;
                prevNum = -1;
            }
        }

        return i==0 && q.isEmpty();
    }
}