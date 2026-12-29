class LRUCache {
    HashMap<Integer,Node> map=new HashMap<>();
    Node head=new Node(-1,-1);
    Node tail=new Node(-1,-1);
    int cap;
    class Node{
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }

    }
    public void insertAtHead(Node node){
        Node temp=head.next;
        head.next=node;
        node.prev=head;
        node.next=temp;
        temp.prev=node;
    }
    public void remove(Node node){
        Node b=node.prev;
        Node a=node.next;
        b.next=a;
        a.prev=b;
    }
    public LRUCache(int capacity) {
        this.cap=capacity;
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            remove(node);
            insertAtHead(node);
            return node.value;  
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(!map.containsKey(key)){
            Node newNode=new Node(key,value);
            if(map.size()<cap){
                insertAtHead(newNode);
                map.put(key,newNode);
            }
            else{
                Node del=tail.prev;
                remove(del);
                map.remove(del.key);
                insertAtHead(newNode);
                map.put(key,newNode);
            }
        }
        else{
            Node node=map.get(key);
            remove(node);
            node.value=value;
            insertAtHead(node);
        }
        }
    
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */