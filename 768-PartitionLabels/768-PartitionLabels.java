// Last updated: 12/11/2026, 3:00:44 PM
class Solution {
    public List<Integer> partitionLabels(String s) {
        // store the last index
        int[] last = new int[26];
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        int lastIndex = 0;
        int count = 0;
        for(int i=0; i<s.length(); i++){
            count++;
            lastIndex = Math.max(last[s.charAt(i) - 'a'], lastIndex);

            if(lastIndex == i){
                ans.add(count);
                count = 0;
            }
        }

        return ans;
    }
}