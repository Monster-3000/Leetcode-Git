class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();
        for(String st:tokens){
            if(!st.equals("+") && !st.equals("-") && !st.equals("/") && !st.equals("%") && !st.equals("*")){
                s.push(Integer.parseInt(st));
            }
            else{
                int b = s.peek();
                s.pop();
                int a = s.peek();
                s.pop();
                switch(st){
                    case "+" -> {
                        s.push(a+b);
                    }
                    case "-" -> {
                        s.push(a-b);
                    }
                    case "/" -> {
                        s.push(a/b);
                    }
                    case "*" -> {
                        s.push(a*b);
                    }
                    case "%" -> {
                        s.push(a%b);
                    }
                    // default -> continue;
                }

            }
        }
        return s.peek();
    }
}