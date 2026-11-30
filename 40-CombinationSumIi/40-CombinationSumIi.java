// Last updated: 11/30/2026, 7:15:28 PM
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        int n = candidates.length;
        List<Integer> chunk = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        helper(0, chunk, res, target, n, candidates);
        return res;
    }

    private void helper(int idx, List<Integer> chunk, List<List<Integer>> res, int target, int n,
            int[] candidates) {
        if (target == 0) {
            res.add(new ArrayList<>(chunk));
            return;
        }

        for (int i = idx; i < n; i++) {
            if (i > idx && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (candidates[i] > target)
                break;
            // Accepting the number
            chunk.add(candidates[i]);
            helper(i + 1, chunk, res, target - candidates[i], n, candidates);
            chunk.remove(chunk.size() - 1);
        }
    }
}