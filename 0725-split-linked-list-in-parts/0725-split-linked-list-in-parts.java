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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ArrayList<ListNode> arr = new ArrayList<>();
        ListNode temp = head;
        int n=0;
        while(temp!=null){
            n++;
            temp = temp.next;
        }
        temp = head;
        int size = n/k;
        int extra  = n%k;

        ListNode a = head; ListNode t1=a;
        while(k>0){

             // Empty part handle
            if(a == null) {
                arr.add(null);
                k--;
                continue;
            }
            t1 = a;

            for(int i=1;(extra>0)?i<=size:i<size;i++){
              t1 = t1.next;
             }
             arr.add(a);
              a = t1.next;
               t1.next=null;
             t1 = a;
            

            k--;
             if(extra>0) extra--;  
        }
        ListNode[] ans = new ListNode[arr.size()];
          for(int i=0;i<arr.size();i++){
            ans[i] = arr.get(i);
          }
        return ans;
    }
}