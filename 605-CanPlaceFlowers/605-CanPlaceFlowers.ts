// Last updated: 11/30/2026, 7:12:02 PM
function canPlaceFlowers(nums: number[], t: number): boolean {
    let cnt: number = 0;
    const n: number = nums.length;
    for(let i: number = 0; i<n; i++){
        if (nums[i] === 0) {
            const leftEmpty: boolean = (i === 0) || (nums[i - 1] === 0);
            const rightEmpty: boolean = (i === n - 1) || (nums[i + 1] === 0);

            if (leftEmpty && rightEmpty) {
                nums[i] = 1;
                cnt++;
                
                if (cnt >= t) {
                    return true;
                }
            }
        }
    }
    return cnt >= t? true: false;
};