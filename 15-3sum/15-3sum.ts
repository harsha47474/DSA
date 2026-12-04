// Last updated: 12/4/2026, 7:59:13 PM
function threeSum(nums: number[]): number[][] {
    const n: number = nums.length;
    nums.sort((a, b) => a - b)
    let ans: number[][] = [];

    for (let i = 0; i < n; i++) {
        if (i > 0 && nums[i] == nums[i - 1]) continue;
        let left: number = i + 1;
        let right: number = n - 1;

        while (left < right) {
            let sum = nums[i] + nums[left] + nums[right];
            if (sum == 0) {
                ans.push([nums[i], nums[left], nums[right]]);

                while (left < right && nums[left] == nums[left + 1]) left++;
                while (left < right && nums[right] == nums[right - 1]) right--;
                left++;
                right--;
            } else if (sum < 0) {
                left++
            } else {
                right--;
            }
        }
    }
    return ans;
};