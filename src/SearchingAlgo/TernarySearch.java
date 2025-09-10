package SearchingAlgo;

public class TernarySearch {
    /**
     * Ternary Search works on Sorted List it Recursively divides the item into 3 parts  then recursively search for the item
     *
     * time Complexity   O(LOG3 N) for division calls
     * Space complexity  O(LOG3 N) for recursive calls
     *
     * Ternary search is slower than the Binary search becauseit has many comparison
     */
    public static int ternarySearch(int [] items,int item){
      return ternarySearch(items,item,0,items.length-1);
    }
    private static int ternarySearch(int [] items,int item,int start,int end){
        if (start > end)
            return -1;
     var partionSize =(end -start)/3;
     var mid1Index = start + partionSize;
     var mid2Index =end-partionSize;

     if (items[mid1Index] == item) return  mid1Index;
     if (items[mid2Index] == item) return mid2Index;
     if (item < items[mid1Index])
         return ternarySearch(items,item,start,mid1Index-1);
     else if (item > items[mid1Index] && item <items[mid2Index])
            return ternarySearch(items,item,mid1Index +1,mid2Index-1);
     else if (item > items[mid2Index])
         return ternarySearch(items,item,mid2Index+1,end);

     return -1;
    }
}
