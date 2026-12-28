class MyCircularDeque {
    Queue<Integer> q = new LinkedList<>();
    int capacity;
    public MyCircularDeque(int k) {
        capacity = k;
    }
    
    public boolean insertFront(int value) {
        Queue<Integer> q1 = new LinkedList<>();
        if(q.size()<capacity){
            while(q.isEmpty()==false){
                q1.add(q.poll());
            }
            q.add(value);
            while(q1.isEmpty()==false){
                q.add(q1.poll());
            }
            return true;
        }
        else{
            return false;
        }
    }
    
    public boolean insertLast(int value) {
        if(q.size()<capacity){
            q.add(value);
            return true;
        }
        else{
            return false;
        }

    }
    
    public boolean deleteFront(){
        if(q.isEmpty()==false){
             q.poll();
             return true;
        }
        else{
            return false;
        }
    }
    
    public boolean deleteLast() {
        Queue<Integer> q2 = new LinkedList<>();
        if(q.isEmpty()==false){
            while(q.size()>1){
                q2.add(q.poll());
            }
            q.poll();
            while(q2.isEmpty()==false){
                q.add(q2.poll());
            }
            return true;
        }
        else{
            return false;
        }
    }
    
    public int getFront() {
        if(!q.isEmpty()){
            return q.peek();
        }
        else{
            return -1;
        }
    }
    
    public int getRear() {
        Queue<Integer> q2 = new LinkedList<>();
        if(!q.isEmpty()){
            while(q.size()>1){
                q2.add(q.poll());
            }
            int k = q.peek();
            q2.add(q.poll());
            while(q2.isEmpty()==false){
                q.add(q2.poll());
            }
            return k;
        }
        else{
            return -1;
        }
    }
    
    public boolean isEmpty() {
        return q.isEmpty();
    }
    
    public boolean isFull() {
        if(q.size()==capacity){
            return true;
        }
        else{
            return false;
        }
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */