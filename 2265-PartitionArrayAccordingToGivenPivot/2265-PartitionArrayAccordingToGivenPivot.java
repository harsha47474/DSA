// Last updated: 11/30/2026, 7:09:45 PM
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] sortedNums = new int[nums.length];
        int k = 0;

        // push at the start
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < pivot) {
                sortedNums[k] = nums[i];
                k++;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == pivot) {
                sortedNums[k] = nums[i];
                k++;
            }
        }

        // push at the end
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > pivot) {
                sortedNums[k] = nums[i];
                k++;
            }
        }
        return sortedNums;
    }
}