package NonLinearDataStructures.heap;

public class Heapify {
    public  static void heapify(int [] items){
        var lastParentIndex =items.length/2 -1;
        for (int i=lastParentIndex;i>=0 ;i--){
            heapify(items,i);
        }
    }
    private static void heapify(int[] items,int index){
        var largerIndex = index;

        var leftIndex =index*2+1;
        if (leftIndex < items.length && items[leftIndex] > items[largerIndex])
            largerIndex=leftIndex;

        var rightIndex = index*2 +2;
        if (rightIndex < items.length && items[rightIndex] > items[largerIndex])
            largerIndex=rightIndex;

        if (index==largerIndex)
            return;
        swap(items,index,largerIndex);
        heapify(items,largerIndex);

    }


    private static void swap(int[] items,int first,int second){
        var temp = items[first];
        items[first]= items[second];
        items[second]=temp;
    }
}
