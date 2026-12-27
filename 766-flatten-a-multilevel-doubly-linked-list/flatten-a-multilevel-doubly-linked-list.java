/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        Node curr=head;
        while(curr!=null){
            Node Next=curr.next;
            if(curr.child!=null){
                curr.next=flatten(curr.child);
                curr.next.prev=curr;
                curr.child=null;
            
            while(curr.next!=null){
                curr=curr.next;
            }
            if(Next!=null){
                curr.next=Next;
                Next.prev=curr;
            }
            }
            curr=curr.next;
        }
        return head;
    }
}