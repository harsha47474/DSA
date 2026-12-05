// Last updated: 12/5/2026, 7:20:46 PM
function twoSum(numbers: number[], target: number): number[] {
    let left: number = 0;
    let right: number = numbers.length - 1;

    while(left <= right){
        const sum: number = numbers[left] + numbers[right];
        if(sum == target){
            return [left+1, right+1];
        }
        else if(sum < target){
            left++;
        } else{
            right--;
        }
    }

    return [-1,-1];
};