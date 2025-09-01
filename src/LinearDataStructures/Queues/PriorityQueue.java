package LinearDataStructures.Queues;

public class PriorityQueue {
    private int[] items ;
    private int count;
    private  int front;
    private  int rear;
    private  int capacity;

    public PriorityQueue(int capacity) {
        items = new int[capacity];
    }
    public void enqueue(int item) {
        if (isFull()) throw new IllegalArgumentException("Queue full");
        rear = shiftItemsToRighttoInsert(item);
        items[rear]=item;
        rear=(rear)%items.length;
        count++;
    }

    public int dequeue(){
        if (isEmpty())throw new IllegalArgumentException("Queue empty");
        var item =items[front];
        count--;
        items[front++]=0;
        return item;
    }
    private int shiftItemsToRighttoInsert(int item) {
        int i;
        for ( i = count - 1; i >= 0; i--) {
            if (items[i] > item) {
                items[i + 1] = items[i];
            } else break;
        }
        return i+1;
    }
//    private int shiftItemsToRightCreateSpace(int item) {
//        items[i+1]=items[i];
//    }

    public int peek(){
        if (isEmpty())throw new IllegalArgumentException("Queue empty");
        return items[front];
    }
    private boolean isEmpty() {
        return count<=0;
    }


    private boolean isFull() {
        return count== items.length;
    }
    public void printQueue(){
        System.out.println(java.util.Arrays.toString(items));
    }

    public void printSize() {
        System.out.println(count);
    }
}
