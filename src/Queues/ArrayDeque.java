package Queues;

import java.util.PriorityQueue;
import java.util.Queue;

public class ArrayDeque {
    private int[] items ;
    private int count;
    private  int front;
    private  int rear;
    private  int capacity;

    public ArrayDeque(int capacity) {
        items = new int[capacity];
    }
    public void enqueue(int item){
        if (isFull()) throw new IllegalArgumentException("Queue full");
        items[rear]=item;
        rear=(rear+1)%items.length;
        count++;
    }
    public int dequeue(){
        if (isEmpty())throw new IllegalArgumentException("Queue empty");
        var item =items[front];
        count--;
        items[front]=0;
        front=(front+1)%items.length;
        return item;
    }
   public int peek(){
       if (isEmpty())throw new IllegalArgumentException("Queue empty");
       return items[front];
   }
    private boolean isEmpty() {
        return count<=0;
    }


    private boolean isFull() {
        return count>= items.length;
    }
    public void printArray(){
        System.out.println(java.util.Arrays.toString(items));
    }

    public void printSize() {
        System.out.println(count);
    }
}
