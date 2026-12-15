// Last updated: 12/15/2026, 6:09:57 PM
class Solution {
    public int[] arrayRankTransform(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int num : arr) {
            if(set.add(num)) {
                pq.offer(num);
            }
        }

        int rank = 1;

        while(!pq.isEmpty()) {
            map.put(pq.poll(), rank++);
        }

        for(int i = 0; i < arr.length; i++) {
            arr[i] = map.get(arr[i]);
        }

        return arr;
    }
}