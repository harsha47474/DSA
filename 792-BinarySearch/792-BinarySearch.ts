// Last updated: 11/30/2026, 7:11:41 PM
function search(nums: number[], target: number): number {
    const n: number = nums.length;
    let l: number = 0;
    let r: number = nums.length;

    while(l<=r){
        const mid: number = Math.floor(l+(r-l)/2);
        if(nums[mid] == target) return mid;
        else if(nums[mid] < target) l = mid + 1;
        else r = mid - 1;
    }

    return -1;
};