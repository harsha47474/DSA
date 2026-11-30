// Last updated: 11/30/2026, 7:16:03 PM
class Solution {
    public int romanToInt(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int count=0;

        for(int i=0;i<s.length();i++){
            int ch = map.get(s.charAt(i));
            if(i<s.length()-1 && ch<map.get(s.charAt(i+1))){
                count+= map.get(s.charAt(i+1))-ch;
                i++;
            }else{
                count+=ch;
            }
        }
        return count;
    }
}