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
     public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode fwd = null;
        while(curr!=null){
            fwd = curr.next;
            curr.next=prev;
            prev=curr;
            curr=fwd;
        }
        return prev;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
           ListNode t1 =  reverseList(l1);
           ListNode t2 =  reverseList(l2);
           ListNode dummy = new ListNode(-1);
           ListNode t = dummy;
            int carry=0;int digit=0; int sum =0;
             while(t1!=null || t2!=null){
                int x = (t1 != null) ? t1.val : 0;  // gpt
                int y = (t2 != null) ? t2.val : 0;
                 sum = x+y+carry;
                 digit = sum%10;
                carry = sum/10;
                ListNode a = new ListNode(digit);
                t.next = a;
                t=a;
                if(t1 != null) t1 = t1.next; // condition gpt
                if(t2 != null) t2 = t2.next;
             }

                dummy = dummy.next;
             if(carry==1){
                ListNode b = new ListNode(carry);
                t.next = b;
             }

             ListNode c = reverseList(dummy);
             return c;

    }
}