// Last updated: 11/30/2026, 7:13:15 PM
class Solution {
    private final Random rand = new Random();

    public int findKthLargest(int[] nums, int k) {
        List<Integer> list = new ArrayList<>();
        for (int num : nums)
            list.add(num);

        return helper(list, k);
    }

    private int helper(List<Integer> nums, int k) {
        int pivot = nums.get(rand.nextInt(nums.size()));

        List<Integer> left = new ArrayList<>();
        List<Integer> mid = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        for (int num : nums) {
            if (num > pivot)
                left.add(num);
            else if (num == pivot)
                mid.add(num);
            else
                right.add(num);
        }

        if (k <= left.size())
            return helper(left, k);
        else if (k > left.size() + mid.size())
            return helper(right, k - left.size() - mid.size());

        return pivot;
    }
}