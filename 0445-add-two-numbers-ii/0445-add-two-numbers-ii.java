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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode prev1 = null;
        ListNode prev2 = null;
        while(l1!=null){
            ListNode next = l1.next;
            l1.next = prev1;
            prev1= l1;
            l1 = next;
        }
        while(l2!=null){
            ListNode next = l2.next;
            l2.next = prev2;
            prev2 = l2;
            l2 = next;
        }
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        int carry = 0;
        while(prev1!=null || prev2!=null || carry!=0){
            int sum = carry;
            if(prev1!=null){
                sum+=prev1.val;
                prev1=prev1.next;
            }
            if(prev2!=null){
                sum+=prev2.val;
                prev2=prev2.next;
            }
            carry = sum/10;
            sum = sum%10;
            ListNode next = new ListNode(sum);
            temp.next = next;
            temp = temp.next;
        }
        ListNode curr = dummy.next;
        ListNode prev = null;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}