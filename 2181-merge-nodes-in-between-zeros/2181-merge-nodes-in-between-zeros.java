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
    public ListNode mergeNodes(ListNode head) {
        ListNode t2 = head.next;
        ListNode dummy  = new ListNode(-1);
        ListNode t = dummy;
        int s=0;
        while(t2!=null){
            if(t2.val!=0){
                s+=t2.val;
                t2=t2.next;
            }
            else{
                 ListNode x = new ListNode(s);
                 t.next=x;
                 t=x;
                 s=0;
                 t2=t2.next;
            }
        }
        return dummy.next;

    }
}