package NonLinearDataStructures.heap;

import java.util.Arrays;

public class HeapSort {
    public static void sort(int [] numbers){
        var heap = new MaxHeap();
        for (var number:numbers)
            heap.insert(number);
        while (!heap.isEmpty()){
            for (var i= numbers.length-1;i>=0 ;i--) {
                numbers[i] = heap.remove();
            }
        }
        System.out.println(Arrays.toString(numbers));
    }
}
