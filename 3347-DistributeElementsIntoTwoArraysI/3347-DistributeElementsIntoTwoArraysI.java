// Last updated: 11/30/2026, 7:08:50 PM
class Solution {
    public int[] resultArray(int[] nums) {
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        int n = nums.length;
        arr1.add(nums[0]);
        arr2.add(nums[1]);

        for(int i=2; i<n; i++){
            if(arr2.get(arr2.size()-1) > arr1.get(arr1.size()-1)) arr2.add(nums[i]);
            else arr1.add(nums[i]);
        }
        int[] res = new int[nums.length];
        for(int i=0; i<arr1.size(); i++){
            res[i] = arr1.get(i);
        }
        for(int i=0; i<arr2.size(); i++){
            res[i+arr1.size()] = arr2.get(i);
        }

        return res;
    }
}