class Node{
    public Integer val;
    Node prev = new Node();
    Node next = new Node();
    Node(Integer val1){
        val = val1;
        prev = null;
        right = null;
    }

    Node getRight(){
        return right.val;
    }

    void setRight(Node rigth_x){
        right.val = right_x;
    }

    Node getLeft(){
        return left.val;
    }

    void setLeft(Node rigth_x){
        left.val = left_x;
    }


}


class MyMAinFunction{
    public static void main(String[] args) {
       
    }
}