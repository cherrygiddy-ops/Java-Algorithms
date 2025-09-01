package LinearDataStructures.stacks;

import java.util.Arrays;

public class TwoStacks {
    private int[] items ;
   private int pointer1;
   private int pointer2;
   private int capacity;

    public TwoStacks(int capacity) {
        if (capacity <=0)throw new IllegalArgumentException("pass correct capacity");
        this.items =  new int[capacity];
        this.pointer1 = -1;
        this.pointer2 = capacity;
        this.capacity = capacity;
    }

    public void push1(int item){
        if (isFull1())throw  new StackOverflowError("stack full");
        items[++pointer1]=item;

    }
    public int pop1(){
        if (isEmpty1())throw new IllegalArgumentException("stack is empty");
        return items[pointer1--];
    }

    private boolean isEmpty1() {
        return pointer1==-1;
    }

    private boolean isFull1() {
        return pointer1+1==pointer2;
    }

    public void push2(int item){
        if (isFull2())throw  new StackOverflowError("stack full");
        items[--pointer2] = item;
    }
    public int pop2(){
        if (isEmpty2())throw new IllegalArgumentException("stack is empty");
        return items[pointer2++];

    }

    private boolean isEmpty2() {
        return pointer2==capacity;
    }

    private boolean isFull2() {
        return pointer2-1 ==pointer1;
    }
    public void printsStack(){
        System.out.println(Arrays.toString(items));
    }
}
