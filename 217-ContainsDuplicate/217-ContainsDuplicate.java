// Last updated: 11/30/2026, 7:13:19 PM
class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Map<Integer, Integer> map = new HashMap<>();

        // for(int num : nums){
        //     map.put(num, map.getOrDefault(num, 0) + 1);
        // }

        // for(int value : map.values()){
        //     if(value > 1) return true;
        // }

        // return false;

        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            if(set.contains(num)) return true;
            set.add(num);
        }

        return false;
    }
}