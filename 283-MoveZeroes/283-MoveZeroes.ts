// Last updated: 12/4/2026, 7:56:51 PM
/**
 Do not return anything, modify nums in-place instead.
 */
function moveZeroes(nums: number[]): void {
    let idx: number = 0;
    for(let i: number=0; i<nums.length; i++){
        if(nums[i] != 0){
            let temp: number = nums[i];
            nums[i] = nums[idx];
            nums[idx] = temp;
            idx++;
        }
    }
};