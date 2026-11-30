// Last updated: 11/30/2026, 7:16:01 PM
class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        String auxArray=strs[0];
        for(int i=1;i<n;i++){
            String temp="";
            for(int j=0;j<Math.min(auxArray.length() , strs[i].length());j++){
                if(auxArray.charAt(j)==strs[i].charAt(j)){
                    temp += auxArray.charAt(j);      
                }else{
                    break;
                }
            }
            if(auxArray.length() > temp.length()){
                auxArray=temp;
            }
        }
        return auxArray;
    }
}