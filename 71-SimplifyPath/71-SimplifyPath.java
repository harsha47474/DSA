// Last updated: 11/30/2026, 7:15:03 PM
class Solution {
    public String simplifyPath(String path) {
        Deque<String> st = new ArrayDeque<>();
        String[] strs = path.split("/+");
        int n = strs.length;
        for(String s: strs){
            if(s.equals("") || s.equals(".")){
                continue;
            }

            if(s.equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }else {
                st.push(s);
            }
        }

        if(st.isEmpty()){
            return "/";
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append("/");
            sb.append(st.removeLast());
        }

        return sb.toString();
    }
}