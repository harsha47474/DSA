// Last updated: 11/30/2026, 7:15:29 PM
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n = candidates.length;
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> stack = new ArrayList<>();
        helper(0, target, res, stack, candidates, n);
        return res;
    }

    private void helper(int i, int target, List<List<Integer>> res, List<Integer> stack, int[] nums, int n) {
        if (i == n) {
            if (target == 0) {
                res.add(new ArrayList<>(stack));
                return;
            }
            return;
        }

        // condition for taking the number
        if (target >= nums[i]) {
            stack.add(nums[i]);
            helper(i, target - nums[i], res, stack, nums, n);
            stack.remove(stack.size() - 1);
        }
        helper(i + 1, target, res, stack, nums, n);
    }
}