class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.empty()){
                st.push(s.charAt(i));
            }
            else if(st.peek()!=s.charAt(i)){
                st.push(s.charAt(i));
            }
            else if(st.peek()==s.charAt(i)){
                st.pop();
            }
        }
        StringBuilder sb = new StringBuilder();
        while(st.empty()==false){
            sb.append(st.peek());
            st.pop();
        }
        return sb.reverse().toString();
    }
}