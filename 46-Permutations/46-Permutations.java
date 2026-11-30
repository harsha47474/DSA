// Last updated: 11/30/2026, 7:15:25 PM
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        backtrack(0, res, list, nums);
        return res;
    }

    private static void backtrack(int idx, List<List<Integer>> res, List<Integer> list,
            int[] nums) {
        // base case
        if(idx == nums.length){
            res.add(new ArrayList<>(list));
            return;
        }

        // iteration
        for (int i = 0; i < nums.length; i++) {
            if(list.contains(nums[i])) continue;
            list.add(nums[i]);
            backtrack(idx+1, res, list, nums);
            list.remove(list.size()-1);
        }
    }
}