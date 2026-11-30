// Last updated: 11/30/2026, 7:13:42 PM
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();
        for(String str: tokens){
            if(str.equals("*")){
                    int elem1 = st.pop();
                    int elem2 = st.pop();
                    st.push(elem1 * elem2);
            }
            else if(str.equals("/")){
                    int elem1 = st.pop();
                    int elem2 = st.pop();
                    st.push(elem2 / elem1);
            }
            else if(str.equals("+")){
                    int elem1 = st.pop();
                    int elem2 = st.pop();
                    st.push(elem1 + elem2);
            } else if(str.equals("-")) {
                    int elem1 = st.pop();
                    int elem2 = st.pop();
                    st.push(elem2 - elem1);
            }else{
                st.push(Integer.parseInt(str));
            }
        }
        return st.peek();
    }
}