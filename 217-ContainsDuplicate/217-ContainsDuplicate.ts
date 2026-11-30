// Last updated: 11/30/2026, 7:13:13 PM
function containsDuplicate(nums: number[]): boolean {
    let st = new Set<Number>();
    const n = nums.length;
    for(let i: number=0; i<n; i++){
        if(st.has(nums[i])) return true;
        st.add(nums[i]);
    }
    return false;
};