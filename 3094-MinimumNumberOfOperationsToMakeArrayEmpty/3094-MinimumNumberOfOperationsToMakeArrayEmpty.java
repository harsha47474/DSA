// Last updated: 11/30/2026, 7:08:59 PM
class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int steps = 0;
        for (Integer val : map.values()) {
            if (val < 2)
                return -1;
            int rem = val % 3;
            if (rem == 0) {
                steps += val / 3;
            } else if (rem == 2) {
                steps += val / 3;
                val = val % 3;
                steps += val / 2;
            } else {
                int st = (val / 3) - 1;
                if (st > 0) {
                    steps += st;
                    val = val - (3*st);
                }
                steps += val / 2;
            }
        }

        return steps;
    }
}