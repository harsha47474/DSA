// Last updated: 11/30/2026, 7:15:23 PM
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean[] marker = new boolean[nums.length];
        Arrays.sort(nums);
        backtrack(0, res, list, nums, marker);
        return res;
    }

    private static void backtrack(int idx, List<List<Integer>> res, List<Integer> list,
            int[] nums, boolean[] marker) {
        // base case
        if (list.size() == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        // iteration
        for (int i = 0; i < nums.length; i++) {
            if (marker[i])
                continue;
            if (i > 0 && nums[i - 1] == nums[i] && !marker[i - 1])
                continue;
            list.add(nums[i]);
            marker[i] = true;
            backtrack(idx + 1, res, list, nums, marker);
            list.remove(list.size() - 1);
            marker[i] = false;
        }
    }
}