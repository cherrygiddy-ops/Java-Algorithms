package SortingAlgorithms;

public class SelectionSort {
    /**
     * selection sort works by selecting the next minimum item int items then swap it with the first item in the items then do so recursively until the items is sorted
     *              BEST           WORST
     *  passes      O(N)            O(N)
     *  comparison  O(N)            O(N)
     *              O(N^2)          O(N^2)
     */
    public static void sort(int[] items) {
        for (var i = 0; i < items.length; i++) {
            int minIndex = getMinIndex(items, i);
            swap(items,i,minIndex);
        }
    }

    private static int getMinIndex(int[] items, int i) {
        int minIndex = i;
        for (var j = i; j < items.length; j++) {
            if (items[j] < items[minIndex]) {
                minIndex=j;
            }
        }
        return minIndex;
    }

    private static void swap(int [] items,int index1,int index2){
        var temp =items[index1];
        items[index1]=items[index2];
        items[index2]=temp;
    }
}
