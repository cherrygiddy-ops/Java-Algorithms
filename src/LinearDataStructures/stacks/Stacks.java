package LinearDataStructures.stacks;

import java.util.Arrays;

public class Stacks {
    private int[] items = new int[5];
    private int count;
    public void push(int item){
        if (isFull())
            throw new IllegalArgumentException("Stack full");
        items[count++]=item;
    }


    public int pop(){
        if (isEmpty())throw new StackOverflowError("Empty stack");
        return items[--count];
    }
    public int peek(){
        if (isEmpty())throw new StackOverflowError("Empty stack");
        return items[count-1];
    }
   public void printStack(){
        var filledArray = Arrays.copyOf(items,count);
       System.out.println(Arrays.toString(filledArray));
   }
   public int getSize(){
        return count;
   }
    private boolean isFull() {
        return count >= items.length;
    }
    private boolean isEmpty() {
        return count==0;
    }
}
