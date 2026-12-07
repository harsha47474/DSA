// Last updated: 12/7/2026, 10:48:05 PM
function findMaxAverage(nums: number[], k: number): number {
    // left and right pointer that will form a window of k
    let left: number = 0;
    let right: number = 0;
    const n: number = nums.length;

    // k is greater than the length of nums then no average exist
    if(k > n) return 0;

    // calculate the running sum and initialize an avg
    let maxAvg: number = -Infinity;
    let sum: number = 0;
    while(right < k){
        sum+= nums[right];
        right++;
    }

    // calculate the avg of the window'
    if((sum / k) > maxAvg){
        maxAvg = sum/k;
    }

    for(let i: number = right; i<n; i++){
        sum = sum + nums[i] - nums[left++];
        if((sum / k) > maxAvg) maxAvg = sum/k;
    }

    return maxAvg;
};