package SortingAlgorithms;

import java.util.Arrays;

public class MergeSort {
    /**
     * works by dividing an array into two parts thats left and right and it recursively divide it until its no longer divisible thats an array with a single
     * element then its begins reading out that single element from left and right array and merging it resulting in a sorted array
     *               BEST (Sorted array)          WORST
     *  dividing      O(log N)          O(log N)
     *  merging       O(N)                 O(N) reading every single item in both array just for comparison
     *        total   O(N log N)          O(N log N)
     *  Space         O(N)                 O(N)
     */
    public static void sort(int [] items){
        if (items.length <2 )return;

        var middleIndex =items.length/2;
        int [] leftArrayItems = new int[middleIndex];
        int [] rightArrayItems= new int[items.length-middleIndex];

        for (var i=0;i<middleIndex;i++)
            leftArrayItems[i]=items[i];

        for (var i=middleIndex;i< items.length;i++){
            rightArrayItems[i-middleIndex]=items[i];
        }

        sort(leftArrayItems);
        sort(rightArrayItems);

        //mergeResults
        mergeResults(items,leftArrayItems,rightArrayItems);
       }

    private static void mergeResults(int[] results, int[] leftArrayItems, int[] rightArrayItems) {
        int i=0;int j=0; int k =0;

        while (i < leftArrayItems.length && j < rightArrayItems.length){
            if (leftArrayItems[i] <= rightArrayItems[j])
                results[k++]= leftArrayItems[i++];
            else
                results[k++]= rightArrayItems[j++];
        }

        while (i < leftArrayItems.length)
            results[k++]= leftArrayItems[i++];

        while (j < rightArrayItems.length)
            results[k++]= rightArrayItems[j++];
    }


}
