package SearchingAlgo;

public class BinarySearch {
    /**
     * Bianary Search works on Sorted List it Recursively divides the item into half  then recursively search for the item
     *
     * time Complexity   O(LOG N) for division calls
     * Space complexity  O(LOG N) for recursive calls
     */
    public static int searchRecursively(int [] items, int item){
        return searchRecursively(items,item,0,items.length-1);
    }
    public static int searchRecursively(int [] items, int item,int start,int end){
        if (start >end)
            return -1;
        var middleIndex = (start+end ) /2;

        if (items[middleIndex]==item) return middleIndex;

        if (item <items[middleIndex])
            return searchRecursively(items,item,start,middleIndex-1);
        return searchRecursively(items,item,middleIndex+1,end);

    }
    public static int searchIteratively(int [] items, int item){
        int left =0;
        int right = items.length-1;

        while (left <= right){
            var middleIndex = (left +right)/2;

            if (items[middleIndex] ==item) return middleIndex;

            if (item <items[middleIndex])
                right =middleIndex -1;
            else
                left=middleIndex +1;
        }
        return -1;
    }
}
