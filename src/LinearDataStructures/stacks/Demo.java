package LinearDataStructures.stacks;

public class Demo {
    public static void show(){
     var minStack = new MinStack();
     minStack.push(5);
     minStack.push(2);
     minStack.push(10);
     minStack.push(1);
        System.out.println(minStack.min());
     minStack.pop();
        System.out.println(minStack.min());
     minStack.printStack();
    }
}
