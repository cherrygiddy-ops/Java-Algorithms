package SearchingAlgo;

public class ExponentialSearch {
    /**
     * the idea behind the exponential search is to  start from the smaller size array then check the item at upper bound if it holds the larger item than the
     * target could be on that block then we do a Binary search on that block other wise  we double the upper bound and repeat the same procedure again
     *
     * Time Complexity -> O (LOG i) since we only do a search on that possible block leaving the other block
     *
     * range =[bound/2,bound]
     */

    public static int search (int [] items,int target){
        int bound = 1;

        while ( bound < items.length &&items[bound] < target)
            bound *=2;

        var left = bound /2;
        var right = Math.min(bound, items.length-1);

        return BinarySearch.searchRecursively(items,target,left,right);
    }
}
