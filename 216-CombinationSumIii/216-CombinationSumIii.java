// Last updated: 11/30/2026, 7:13:11 PM
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        int[] nums = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();

        helper(0, res, ans, k, n, nums);
        return res;
    }

    private void helper(int idx, List<List<Integer>> res, List<Integer> ans, int k, int target, int[] nums) {
        if (ans.size() == k) {
            if (target == 0) {
                res.add(new ArrayList<>(ans));
                return;
            }
            return;
        }

        for (int i = idx; i < nums.length; i++) {
            ans.add(nums[i]);
            helper(i + 1, res, ans, k, target - nums[i], nums);
            ans.remove(ans.size() - 1);
        }
    }
}