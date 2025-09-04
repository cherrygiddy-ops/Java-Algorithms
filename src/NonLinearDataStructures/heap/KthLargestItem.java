package NonLinearDataStructures.heap;

public class KthLargestItem {
    private static final MaxHeap heap= new MaxHeap();
    public static void find(int[] items,int k){
        for (var item:items)
            heap.insert(item);
        for (var i=0;i<k-1;i++)
            heap.remove();
        System.out.println(heap.getMax());
    }
}
