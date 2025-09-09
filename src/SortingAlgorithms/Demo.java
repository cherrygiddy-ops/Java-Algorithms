package SortingAlgorithms;

import java.util.Arrays;

public class Demo {
    public static void show(){
        int[] items = {2,3,4,3,25,3,8,6};
        BucketSort.sort(items,6);
        System.out.println(Arrays.toString(items));
    }
}
