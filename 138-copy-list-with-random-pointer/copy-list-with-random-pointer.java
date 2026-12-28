/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null){
            return null;
        }
        HashMap<Node,Node> map=new HashMap<>();
        Node oldTemp=head;
        Node newHead=new Node(head.val);
        Node newTemp=newHead;
        map.put(oldTemp,newTemp);
        oldTemp=oldTemp.next;
        while(oldTemp!=null){
            Node Next=new Node(oldTemp.val);
            map.put(oldTemp,Next);
            newTemp.next=Next;
            oldTemp=oldTemp.next;
            newTemp=newTemp.next;
        }
        oldTemp=head;
        newTemp=newHead;
        while(oldTemp!=null){
            if(oldTemp.random!=null){
                newTemp.random=map.get(oldTemp.random);
            }
            else{
                newTemp.random=null;
            }
            oldTemp=oldTemp.next;
            newTemp=newTemp.next;
        }
        return newHead;
    }
}