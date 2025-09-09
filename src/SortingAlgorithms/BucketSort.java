package SortingAlgorithms;

import java.util.*;

public class BucketSort {
    /**
     * Bucket Sort also uses Basic Maths in a manner that it distribute the items into buckets sort each bucket using underlying diffrent sort algo
     * then iterate over each bucket starting from the first bucket and read each item and fill the input array
     *
     *
     * TIME COMPLEXITY
     *
     *  Space            O(N+K)
     *  Time                                   Best        Worst
     *      distributions :                    O(N)         O(N)
     *      Iterate over buckets:              O(K)         O(K) (we have K BUCKETS)
     *      sorting        :                   O(1)         O(N^2) (all items accidentally allocated to same bucket)
     *
     *              TOTAL                      O(N+K)        O(N^2)
     */
    public static void sort(int [] items,int numberOfBuckets){

        int k=0;
        for (var bucket:getBuckets(items,numberOfBuckets)){
            Collections.sort(bucket);
            //System.out.println(bucket);
            for (var item:bucket)
                items[k++]= item;
        }

    }

    private static List<List<Integer>> getBuckets(int[] items, int numberOfBuckets) {
        List<List<Integer>> buckets = new ArrayList<>();
        for (var i = 0; i< numberOfBuckets; i++){
            buckets.add(new ArrayList<>());
        }

        for (var item: items){
            buckets.get(item / numberOfBuckets).add(item);
        }
        return buckets;
    }


}
