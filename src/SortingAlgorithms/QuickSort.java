package SortingAlgorithms;

public class QuickSort {
    /**
     * Quick sort works by selecting a pivot and making sure that all of item left to pivot is smaller than the pivot its self and all of the item right to pivot is
     * greater than the pivot it uses two pointers thats one for iteration and the other for marking the left boundary and start iterate over the entire array if found the
     * item thats is smaller than the pivot then it will increase the left boundary and do the swap if necessary ,then again pick the next pivot and continue the
     * same process until the array is sorted
     *                                                   BEST                WORST
     *  partitioning                                       O(N)               O(N)
     *  number of times for partitioning                   O(log N)            O( N)if the array is sorted in accenting or descending order
     *                         total                        O(N Log N)          O(N^2)
     *                         SPACE                       O(Long N)            O(N)
     *
     *    Quick sort is more preferable than merge sort because of quick srt doesnt require additional  space
     */

    public static void sort(int [] items){
        sort(items,0, items.length-1);
    }
    private static void sort(int [] items,int start,int end){
        if (start >= end)return;
        var boundary = partition(items,start,end);
        sort(items,start,boundary-1);
        sort(items, boundary+1, end);
    }

    private static int partition(int[] items,int start,int end) {
        var pivot = items[end];
        var boundary = start-1;
        for (var i = start; i <= end; i++)
            if (items[i] <= pivot)
                swap(items,i,++boundary);
        return boundary;
    }

    public static void swap(int[] items,int index1,int index2){
        var temp = items[index1];
        items[index1]= items[index2];
        items[index2]= temp;
    }
}
