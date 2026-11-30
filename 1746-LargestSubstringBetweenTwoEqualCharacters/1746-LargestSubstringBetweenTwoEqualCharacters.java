// Last updated: 11/30/2026, 7:10:12 PM
class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxLength = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                int length = i - map.get(ch) -1;
                maxLength = Math.max(length, maxLength);
            }else{
                map.put(ch, i);
            }
        }
        return maxLength;
    }
}