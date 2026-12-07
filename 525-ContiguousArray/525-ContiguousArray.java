// Last updated: 12/7/2026, 10:48:09 PM
class Solution {
    public int findMaxLength(int[] nums) {
        // earliest index method used here as well like LC 523
        // instead of calculing the number of zeroes and ones
        // we can calculate zeroes + ones = 0
        // we can convert all 0's to -1 and equals 0 ans 1 will lead total sum to zero

        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxLen = 0;
        
        // make all zeroes as -1;
        for(int i=0; i<n; i++){
            if(nums[i] == 0) nums[i] = -1;
        }

        int prefixSum = 0;
        map.put(0, -1);

        for(int i=0; i<n; i++){
            prefixSum += nums[i];

            if(map.containsKey(prefixSum)){
                int len = i - map.get(prefixSum);

                if(maxLen < len){
                    maxLen = len;
                }
            } else {
                map.put(prefixSum, i);
            }
        }

        return maxLen;
    }
}