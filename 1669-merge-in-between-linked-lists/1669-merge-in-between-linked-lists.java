class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode temp = list1;

        for(int i=0; i<a-1; i++){
            temp=temp.next;
        }

        ListNode start = temp;
        ListNode end = temp.next;

        for(int i=a; i<=b; i++){
            end=end.next;
        }

        start.next = list2;

        while(list2.next!=null){
            list2=list2.next;
        }

        list2.next=end;

        return list1;
    }
}