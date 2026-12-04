// Last updated: 12/4/2026, 7:56:48 PM
// 1. calculate the prefix sum
// 2. calculate the range using the formula prefix[right] - prefix[left-1]

class NumArray {
    int[] prefix; // prefix array where the prefix sum will be stored
    public NumArray(int[] nums) {
        this.prefix = new int[nums.length];
        prefix[0] = nums[0];

        // calculates the running total
        for(int i=1; i<nums.length;i++){
            prefix[i] = nums[i] + prefix[i-1];
        }
    }
    
    public int sumRange(int left, int right) {
        // if index starts from 0 then directly return the prefix of right
        // else return the prefix[right] - prefix[left - 1]
        if(left - 1 == -1){
            return prefix[right];
        } else {
            return prefix[right] - prefix[left - 1];
        }
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */