// Last updated: 11/30/2026, 7:08:05 PM
class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        int n = upper - lower + 1;
        int[] hash = new int[n];
        List<List<Integer>> missingRanges = new ArrayList<>();

        for(int num: nums){
            if(num >= lower && num <= upper){
                hash[num - lower]++;
            }
        }
        int start = 0;
        int end = 0;
        for(int i=0; i<hash.length; i++){
            if(hash[i] == 0) end = i+1;
            else{
                if(start != end){
                    List<Integer> list = new ArrayList<>();
                    list.add(start+lower);
                    list.add(end+lower-1);
                    missingRanges.add(list);
                }
                start = i+1;
                end = i+1;
            }
        }
        if(start != end) missingRanges.add(new ArrayList<>(List.of(start+lower, end+lower-1)));
        return missingRanges;
    }
}