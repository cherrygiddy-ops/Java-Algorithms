package NonLinearDataStructures.heap;

public class IsMaxHeap {
    public static boolean isMaxHeap(int [] items){
         return isMaxHeap(items,0);
    }
    private static  boolean isMaxHeap(int [] items,int index){
        var lastParentIndex = (items.length - 2) / 2;
        if (index > lastParentIndex)return true;
        

        var isValidParent = items[index]>=items[leftChildIndex(index)] && items[index]>=items[rightChildIndex(index)];//one family parent and two children

        return isValidParent && isMaxHeap(items,leftChildIndex(index)) && isMaxHeap(items,rightChildIndex(index));//the other families
    }
    private static boolean hasLeftChild(int[] items,int index){
        return leftChildIndex(index) <= items.length;
    }
    private static int leftChildIndex(int index){
        return index*2+1;
    }
    private static boolean hasrightChild(int[] items,int index){
        return rightChildIndex(index) <= items.length;
    }
    private static int rightChildIndex(int index){
        return index*2+2;
    }
}
