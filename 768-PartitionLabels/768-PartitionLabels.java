// Last updated: 12/11/2026, 2:56:28 PM
class Solution {
    public List<Integer> partitionLabels(String s) {
        // store the last index
        HashMap<Character, Integer> lastIndex = new HashMap<>();
        List<Integer> list = new ArrayList<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            lastIndex.put(ch, i); 
        }

        int maxIndex = Integer.MIN_VALUE;
        String s1 = "";
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            s1 = s1 + ch;
            maxIndex = Math.max(maxIndex, lastIndex.get(ch));
            
            if(maxIndex == i){
                list.add(s1.length());
                s1 = "";
            }
        }

        return list;
    }
}