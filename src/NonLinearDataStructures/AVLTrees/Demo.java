package NonLinearDataStructures.AVLTrees;

public class Demo {
    public static void show(){
        var avl = new AVLTree();
        avl.insert(5);
        avl.insert(13);
        avl.insert(12);

        System.out.println(avl.isBalanced());
        System.out.println(avl.isPerfect());
    //   avl.insert(2);
    }
}
