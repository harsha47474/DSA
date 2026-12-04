// Last updated: 12/4/2026, 7:55:31 PM
class Solution {
    public int[] rearrangeBarcodes(int[] barcodes) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int num: barcodes){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(freqMap.get(b), freqMap.get(a))
        );

        pq.addAll(freqMap.keySet());

        Deque<Integer> st = new ArrayDeque<>();
        int[] ans = new int[barcodes.length];
        int idx = 0;
        
        while(!pq.isEmpty()){
            int num = pq.poll();
            ans[idx++] = num;

            freqMap.put(num, freqMap.get(num) - 1);
            if(!st.isEmpty()){
                int prev = st.pop();
                if(freqMap.get(prev) > 0){
                    pq.offer(prev);
                }              
            }

            st.push(num);
        }

        return ans;
    }
}