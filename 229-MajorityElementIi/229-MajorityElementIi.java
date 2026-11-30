// Last updated: 11/30/2026, 7:13:04 PM
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> majorityElems = new ArrayList<>();
        Arrays.sort(nums); 
        int n = nums.length;
        int count=1;
        int min = n/3;
        for(int i=1;i<n;i++){
            if(nums[i] != nums[i-1]){
                if(count>min){
                    majorityElems.add(nums[i-1]);
                }
                count=1;
            }else{
                count++;
            }
        }
        if(count>min){
            majorityElems.add(nums[n-1]);
        }
        return majorityElems;
    }
}