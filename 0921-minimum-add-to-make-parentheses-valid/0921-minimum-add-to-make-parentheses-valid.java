class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st = new Stack<>();
        int count=0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                st.push(ch);
            }
            else if(ch==')'){
                if(st.empty()==false && st.peek()=='('){
                    st.pop();
                }
                else{
                    count++;
                }
            }
        }
        while(st.empty()==false){
            st.pop();
            count++;
        }
        return count;
        
    }
}