// Last updated: 11/30/2026, 7:14:41 PM
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        helper(0, res, ans, nums, n);
        return res;
    }

    private void helper(int idx, List<List<Integer>> res, List<Integer> ans, int[] nums, int n) {
        res.add(new ArrayList<>(ans));
        for (int i = idx; i < n; i++) {
            if (i > idx && nums[i] == nums[i - 1]) {
                continue;
            }
            ans.add(nums[i]);
            helper(i + 1, res, ans, nums, n);
            ans.remove(ans.size() - 1);
        }
    }
}