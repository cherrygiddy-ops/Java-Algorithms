package SearchingAlgo;

public class LinearSearch {
    /**
     * iterate over the list if found the item we return its index
     *   Time complexity
     *      Best O(1) When the target item is front of the list
     *      Worst O(N) at end or item is absent
     *
     * @param items
     * @param item
     */
    public static int search(int []items,int item){
        for (var i =0 ;i<items.length;i++)
            if (items[i]==item)return i;
        return -1;
    }
}
