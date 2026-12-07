// Last updated: 12/7/2026, 10:48:12 PM
class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        map.put(0, -1);

        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];

            int rem = prefixSum % k;

            if(map.containsKey(rem)){
                if(i - map.get(rem) >= 2){
                    return true;
                }
            } else{
                map.put(rem, i);
            }
        }

        return false;
    }
}