package SearchingAlgo;

public class JumpSearch {
    /**
     * the idea behind jump search is to calculate first the blocksize thats the square root of items.length then divide the items into blocks
     * then have two pointers thar determines the start and the start of next block   then  since the item is sorted then in the first block pick the last item
     *  in the block then it compares with the target item if target is greater than the end item then it will continue searching for the
     * possible block and when it finds then it will do a linear search on that block
     *
     * Time complexity is O(square root of N)
     */
    public  static int search(int[] items,int item){
        var blockSize = (int)Math.sqrt(items.length);

        int start = 0;
        int next =blockSize ;

        while (items[next-1] < item){
            start= next;
            if (start >= items.length)break;
            next += blockSize;
            if (next >= items.length)break;
        }

        for (var i =start;i<=next;i++)
            if (items[i]==item)return i;
        return -1;

    }
}
