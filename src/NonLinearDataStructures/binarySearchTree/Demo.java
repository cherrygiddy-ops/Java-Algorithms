package NonLinearDataStructures.binarySearchTree;

public class Demo {
    public static void show(){
        var bs= new BinarySearchTree();
        bs.insert(7);
        bs.insert(4);
        bs.insert(9);
        bs.insert(1);
        bs.insert(6);
        bs.insert(8);
        bs.insert(10);

       // bs.traverseLevelOrder();
        System.out.println(bs.isPerfect());

    }
}
