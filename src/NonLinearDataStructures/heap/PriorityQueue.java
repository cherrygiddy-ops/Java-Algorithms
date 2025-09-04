package NonLinearDataStructures.heap;

public class PriorityQueue {
    private final MaxHeap heap;

    public PriorityQueue() {
        this.heap = new MaxHeap();
    }
    public void  enqueue(int value){
        heap.insert(value);
    }
    public void dequeue(){
        heap.remove();
    }
    public void  isEmpty(){
        heap.isEmpty();
    }

    @Override
    public String toString() {
        return "" + heap ;
    }
}
