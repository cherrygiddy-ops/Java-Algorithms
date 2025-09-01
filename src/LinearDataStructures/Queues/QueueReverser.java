package LinearDataStructures.Queues;

import java.util.Queue;
import java.util.Stack;

public class QueueReverser {
    private Stack<Integer>stack = new Stack<>();
    public  void reverse(Queue<Integer>queue){
        while (!queue.isEmpty())
            stack.push(queue.remove());
        while (!stack.isEmpty())
            queue.add(stack.pop());
    }
    public void reverseFirstKElements(Queue<Integer>queue,int k){
    for (int i=0;i<k;i++){
        stack.push(queue.remove());
    }
    while (!stack.isEmpty()){
        queue.add(stack.pop());
    }
    for (int i =0;i< queue.size()-k;i++){
        queue.add(queue.remove());
    }
    }
}
