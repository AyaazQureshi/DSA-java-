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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode t1 = list1;   ListNode c = list1; 
        ListNode t2 = list2;
        for(int i=1;i<a;i++){
            t1 = t1.next;
        }
        for(int i=1;i<=b+1;i++){
            c=c.next;
        }
        System.out.print(c.val);
        t1.next = t2;
        while(t2.next!=null){
            t2 = t2.next;
        }
        t2.next=c;
        return list1;
    }
}