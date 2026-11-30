// Last updated: 11/30/2026, 7:11:02 PM
class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return countAtMostK(nums, k) - countAtMostK(nums, k-1);
    }

    public int countAtMostK(int nums[], int k) {
        // code here
        int left = 0;
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int right = 0; right < n; right++) {
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            while (map.size() > k) {
                map.put(nums[left], map.get(nums[left]) - 1);
                if (map.get(nums[left]) == 0)
                    map.remove(nums[left]);
                left++;
            }

            count+= right-left+1;
        }
        return count;
    }
}