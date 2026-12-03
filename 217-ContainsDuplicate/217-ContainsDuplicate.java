// Last updated: 12/3/2026, 7:32:16 PM
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for(int num: nums){
            if(set.contains(num)) return true;
            set.add(num);
        }

        return false;
    }
}