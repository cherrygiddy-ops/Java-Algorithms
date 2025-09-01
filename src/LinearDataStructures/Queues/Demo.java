package LinearDataStructures.Queues;

import java.util.ArrayDeque;
import java.util.Queue;

public class Demo {
    public static void show(){
        Queue<Integer>queue = new ArrayDeque<>();
        queue.add(5);
        queue.add(6);
        queue.add(8);
        queue.add(9);
        System.out.println(queue);
        var quer= new QueueReverser();
        quer.reverseFirstKElements(queue,2);
        System.out.println(queue);
    }
}
