// Last updated: 11/30/2026, 7:12:21 PM
class Solution {
    public String frequencySort(String s) {
        StringBuilder newStr = new StringBuilder();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        List<Map.Entry<Character,Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a,b)->b.getValue()-a.getValue());

        for(Map.Entry<Character,Integer> entry: list){
            for(int i=0;i<entry.getValue();i++){
                newStr.append(entry.getKey());
            }
        }
        return newStr.toString();
    }
}