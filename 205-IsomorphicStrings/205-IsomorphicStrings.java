// Last updated: 11/30/2026, 7:13:21 PM
class Solution {
    public boolean isIsomorphic(String s, String t) {

        // ----------------- METHOD 1 ------------------
        // HashMap<Character, Character> mapST = new HashMap<>();
        // HashMap<Character , Character> mapTS = new HashMap<>();

        if(s.length() != t.length()) return false;

        // for(int i=0;i<s.length();i++){
        //     char c1 = s.charAt(i);
        //     char c2 = t.charAt(i);

        //     if(mapST.containsKey(c1)){
        //         if(mapST.get(c1)!=c2) return false;
        //     }else{
        //         mapST.put(c1,c2);
        //     }

        //     if(mapTS.containsKey(c2)){
        //         if(mapTS.get(c2)!=c1) return false;
        //     }else{
        //         mapTS.put(c2,c1);
        //     }
        // }

        // return true;

        //-------------------- METHOD 2 ---------------------

        int[] c1 = new int[256];
        int[] c2 = new int[256];
        for(int i=0;i<s.length();i++){
            if(c1[s.charAt(i)] != c2[t.charAt(i)]) return false;

            c1[s.charAt(i)]=i+1;
            c2[t.charAt(i)]=i+1;
        }
        return true;
    }
}