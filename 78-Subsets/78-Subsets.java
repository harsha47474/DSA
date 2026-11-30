// Last updated: 11/30/2026, 7:14:55 PM
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<Integer> chunks = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        recursiveHelper(0, result, chunks, nums, n);
        return result;
    }

    private void recursiveHelper(int index, List<List<Integer>> result, ArrayList<Integer> output, int[] arr, int n){
        if(index == n){
            result.add(new ArrayList<>(output));
            return;
        }

        // accepting the number
        output.add(arr[index]);
        recursiveHelper(index+1, result, output, arr, n);

        // rejecting the number
        output.remove(output.size() - 1);
        recursiveHelper(index+1, result, output, arr, n);
    }
}