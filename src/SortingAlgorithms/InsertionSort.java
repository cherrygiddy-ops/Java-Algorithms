package SortingAlgorithms;

public class InsertionSort {
    /**
     * works by getting the item and inserting it in the right place i.e if 8 is the known number and 4 is the next number then shift 8 to right to create space
     * for 4 do this recursively thats iterating over the sorted array to insert the new item
     *               BEST           WORST
     *  iteration      O(N)          O(N)
     *  shifting items O(1)          O(N)
     *              O(N)          O(N^2)
     */
    public static void sort(int [] items){
        for (var i=0;i< items.length;i++){
            for (var j=1;j< items.length;j++){
                    var current = items[j];
                    if (items[j-1] >current){
                        items[j]=items[j-1];
                        items[j-1]=current;
                }
            }
        }
    }
}
