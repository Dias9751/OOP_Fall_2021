class LinkedList {
    Node head = new Node();
    Node tail = new Node();
    int size=0;
    LinkedList(){}
    void add(Integer x){
        Node newNode = new Node(x);
        size++;
        if (head=null){
            head = tail = newNode;
        }else{
            tail.next =  newNode;
            newNode.prev = tail;
            tail= newNode; 
        }
    }
    
}
