// Last updated: 11/30/2026, 7:12:44 PM
class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] unique_nums = new int[2];
        int count=0;

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue()==1){
                unique_nums[count] = entry.getKey();
                count++;
            }
        }
        return unique_nums;

    }
}