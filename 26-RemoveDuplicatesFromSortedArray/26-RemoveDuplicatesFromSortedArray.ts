// Last updated: 12/4/2026, 7:59:04 PM
function removeDuplicates(nums: number[]): number {
    let left: number = 1;
    for(let i=1;i<nums.length; i++){
        if(nums[i-1] != nums[i]){
            nums[left] = nums[i];
            left++;
        }
    }
    return left;
};