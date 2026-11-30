// Last updated: 11/30/2026, 7:15:37 PM
class Solution {
    public void nextPermutation(int[] nums) {
        // find out the dip
        int n = nums.length;
        int index = -1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        // edge case
        if (index == -1) {
            reverse(0, n - 1, nums);
            return;
        }

        // find the least largest number than the index
        for (int i = n - 1; i > index; i--) {
            if (nums[i] > nums[index]) {
                int temp = nums[index];
                nums[index] = nums[i];
                nums[i] = temp;
                break;
            }
        }

        reverse(index + 1, n - 1, nums);
        return;
    }

    private static void reverse(int left, int right, int[] array) {
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }
}