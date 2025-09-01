package LinearDataStructures.stacks;

import java.util.Stack;

public class MinStack  {
   private final Stack<Integer>stack = new Stack<>();
   private final Stack<Integer>minstack=new Stack<>();

   public void push(int item){
       stack.push(item);
       if (minstack.isEmpty())
           minstack.push(item);
       else {
           var min =minstack.peek();
           if (item < min)
               minstack.push(item);
       }
   }
   public int min(){
      return minstack.pop();
   }
   public void pop(){
       var item =stack.pop();
       minstack.remove(item);
   }
   public void printStack(){
       System.out.println(stack);
   }
}
