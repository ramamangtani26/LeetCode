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
    public ListNode middleofLL(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null){
           slow=slow.next;
           fast=fast.next.next;
        }
        return slow;
    }
    public ListNode reverseofLL(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode Next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=Next;
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode middle=middleofLL(head);
        ListNode reverse=reverseofLL(middle.next);
        ListNode f1=head;
        ListNode f2=reverse;
        while(f2!=null){
            if(f1.val!=f2.val){
                return false;
            }
            f1=f1.next;
            f2=f2.next;
        }
        return true;

    }
}