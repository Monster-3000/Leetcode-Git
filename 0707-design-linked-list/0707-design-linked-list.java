class MyLinkedList {

    ListNode head;

    public MyLinkedList() {
        head = null;
    }
    
    public int get(int index) {
        ListNode temp = head;
        while(temp!=null && index!=0){
            index--;
            temp=temp.next;
        }
        if(temp==null){
            return -1;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
        ListNode temp = new ListNode(val);
        temp.next = head;
        head = temp;
    }
    
    public void addAtTail(int val) {
        ListNode temp = head;
        if(head==null){
            head = new ListNode(val);
            return;
        }
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next = new ListNode(val);
    }
    
    public void addAtIndex(int index, int val) {
        ListNode temp = head;
        if(index==0){
            addAtHead(val);
            return;
        }
        while(temp!=null && index>1){
            temp = temp.next;
            index--;
        }
        if(temp==null){
            return;
        }
        ListNode next = temp.next;
        temp.next = new ListNode(val);
        temp.next.next = next;
    }
    
    public void deleteAtIndex(int index) {
        ListNode temp = head;
        if(head==null){
            return;
        }
        if(index==0){
            head = head.next;
            return;
        }
        temp = head;
        while(temp!=null && index>1){
            temp = temp.next;
            index--;
        }
        if(temp==null || temp.next==null){
            return;
        }
        temp.next = temp.next.next;
        
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */