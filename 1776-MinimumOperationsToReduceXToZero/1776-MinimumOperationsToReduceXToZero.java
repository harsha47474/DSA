// Last updated: 12/7/2026, 10:46:23 PM
class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        int suffixSum = 0;

        for (int i = n - 1; i >= 0; i--) {
            suffixSum += nums[i];
            map.put(suffixSum, i);
        }

        int minOps = Integer.MAX_VALUE;
        int prefixSum = 0;

        if (map.containsKey(x)) {
            minOps = Math.min(minOps, n - map.get(x));
        }

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            if (prefixSum == x) {
                minOps = Math.min(minOps, i + 1);
            }

            int complement = x- prefixSum;
            if (map.containsKey(complement)) {
                if(i < map.get(complement)){
                    int ops = (i + 1) + (n - map.get(complement));
                    minOps = Math.min(minOps, ops);
                }
            }
        }

        return minOps == Integer.MAX_VALUE ? -1 : minOps;
    }
}