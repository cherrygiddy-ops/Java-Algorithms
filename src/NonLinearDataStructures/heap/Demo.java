package NonLinearDataStructures.heap;

import LinearDataStructures.Hashtables.HashMap;

import java.util.Arrays;

public class Demo {
    public static void  show(){
      int [] a = {5,3,8,4,1,2};
      Heapify.heapify(a);
      System.out.println(IsMaxHeap.isMaxHeap(a));
    }
}
