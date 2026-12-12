/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count = 0;
        ListNode head1 = head;
        while(head1!=null){
            count++;
            head1 = head1.next;
        }

        int s = count;
        if(count==n){
            return head.next;
        }

        head1 = head;

        for(int i=1;i<count-n;i++){
            head1 = head1.next;
        }
        head1.next = head1.next.next;
        
    return head;
    }
}