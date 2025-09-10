package SearchingAlgo;

import SortingAlgorithms.QuickSort;

public class Demo {
    public static void show(){
        int [] numbers ={2,13,6,7,3,54};
         QuickSort.sort(numbers);
        System.out.println(ExponentialSearch.search(numbers,13));
    }
}
