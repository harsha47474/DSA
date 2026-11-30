// Last updated: 11/30/2026, 7:07:54 PM
class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Map<Integer, Integer> map = new TreeMap<>();

        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int i=0;
        while(!map.isEmpty()){
            for(int key : new ArrayList<>(map.keySet())){
                ans[i++] = key;
                int freq = map.get(key);

                if(freq == 1){
                    map.remove(key);
                } else{
                    map.put(key, freq -1 );
                }
            }
        }

        return ans;
    }
}