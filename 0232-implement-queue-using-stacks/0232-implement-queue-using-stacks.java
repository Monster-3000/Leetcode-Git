class MyQueue {
    Stack<Integer> s = new Stack<>();
    public MyQueue() {
        
    }
    
    public void push(int x) {
        Stack<Integer> temp = new Stack<>();
        while(s.empty()==false){
            temp.push(s.peek());
            s.pop();
        }
        s.push(x);
        while(temp.empty()==false){
            s.push(temp.peek());
            temp.pop();
        }
    }
    
    public int pop() {
        int k = s.peek();
        s.pop();
        return k;
        
    }
    
    public int peek() {
        return s.peek();
    }
    
    public boolean empty() {
        return s.empty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */