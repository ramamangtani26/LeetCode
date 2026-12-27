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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode summy=new ListNode(0);
        summy.next=head;
        ListNode leftpre=summy;
        ListNode curr=head;
        for(int i=0;i<left-1;i++){
            leftpre=leftpre.next;
            curr=curr.next;
        }
        ListNode subhead=curr;
        ListNode prev=null;
        for(int i=0;i<=right-left;i++){
            ListNode Next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=Next;
        }
        leftpre.next=prev;
        subhead.next=curr;
        return summy.next;
    }
}