package LinearDataStructures.linkedList;

public class Demo {
    public static void show(){
        var list = new LinkedList();
//        list.addFirst(5);
//        list.addFirst(6);
//        list.addFirst(15);
       var lista= list.createWithLoop();
        System.out.println(lista.hasLoop());
    }
}
