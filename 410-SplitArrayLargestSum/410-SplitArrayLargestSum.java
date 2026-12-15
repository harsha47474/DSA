// Last updated: 12/15/2026, 6:11:13 PM
class Solution {

    public boolean canSplit(int[] nums, int maxAllowed, int k){
        int n = nums.length;
        int subarrays = 1;
        int currentSum = 0;

        for(int num : nums){
            if(currentSum + num > maxAllowed){
                subarrays++;
                currentSum = num;

                if(subarrays > k){
                    return false;
                }
            } else {
                currentSum += num;
            }
        }

        return true;
    }

    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for(int num: nums){
            if(max < num) max = num;
            sum += num;
        }

        int low = max;
        int high = sum;

        int ans = 0;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(canSplit(nums, mid, k)){
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}