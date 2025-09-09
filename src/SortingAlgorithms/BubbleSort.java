package SortingAlgorithms;

public class BubbleSort {
    /** next big or small item get bubble up and ends up in a sorted location
     * TIME COMPLEXITY
     *                  BEST              WORST(Unsorted array)
     *  passes           O(1)             O(N)
     *  Comparison       o(N)             O(N)
     *       total       O(N)             O(N^2)
     */

    public static int[]  sort(int [] items) {

        for (var i = 0; i < items.length; i++) {
            for (var j = i; j < items.length; j++)
                if (items[i] > items[j])
                    swap(items, i, j);
        }

        return items;
    }
    public static void   sort2(int [] items) {
      boolean isSorted ;
        for (var i = 0; i < items.length; i++) {
            isSorted =true;
            for (var j = 1; j < items.length-i; j++)
                if (items[j] < items[j-1]) {
                    swap(items, j, j - 1);
                    isSorted=false;
                }
            if (isSorted)return ;
        }
    }
    private static void swap(int [] items,int index1,int index2){
        var temp =items[index1];
        items[index1]=items[index2];
        items[index2]=temp;
    }
}
