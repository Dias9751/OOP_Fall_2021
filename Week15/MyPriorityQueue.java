public class MyPriorityQueue<E extends Comparable<E>> {
  private Heap<E> heap = new Heap<E>();

  public void enqueue(E newObject) {
    heap.add(newObject);
  }

  public E dequeue() {
    return heap.remove();
  }

  public int getSize() {
    return heap.getSize();
  }

  public static void main(String[] args) {
    MyPriorityQueue<String> pq = new MyPriorityQueue<>();
    pq.enqueue("Apple");
    pq.enqueue("Orange");
    pq.enqueue("Zebra");
    pq.enqueue("Banana");

    while(pq.getSize()!=0){
      System.out.println(pq.dequeue());
    }
  }
}
