// Last updated: 11/30/2026, 7:08:29 PM
class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer> result = new ArrayList<>();
        if(nums == null | nums.length == 0) return result;

        Set<Integer> set = new HashSet<>();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int num: nums){
            set.add(num);
            if(min > num) min = num;
            if(num > max) max = num;
        }

        for(int i=min; i<=max; i++){
            if(!set.contains(i)) result.add(i);
        }

        return result;
    }
}