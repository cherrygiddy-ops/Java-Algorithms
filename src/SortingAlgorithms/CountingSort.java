package SortingAlgorithms;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CountingSort {
    /**
     * Counting Sort uses Basic Maths in a search a way that its get the maximum value in the array and
     * create a frequency array by allocate a space in memory  with the length of a maximum value iterate over the existing array get how many
     * times each number  has appeared and records it in frequencies array after that it will iterate over the frequencies array and fill the input array with their frequencies
     *
     * when to use
     * allocating space is not an issue
     * values are positive integers
     * most of the values in the range are presents
     *
     * TIME COMPLEXITY
     *
     *  Space            O(K)   if K is the maximum value in the input array
     *  Time
     *      populate counts :O(K)
     *      Iterate over counts:O(N)
     *              TOTAL      O(N+K) == O(N) -> Linear Time
     */

    public static void sort(int [] items){
//        Map<Integer,Integer>frequencies= new HashMap<>();
//        for (var item:items) {
//            var count = frequencies.getOrDefault(item, 0);
//            frequencies.put(item,count+1);
//        }
            int index =0;
            var maxLenght =items[index];
        for (int item : items) {
            if (item > maxLenght) {
                maxLenght = item;
                index++;
            }
        }
        int [] newItems = new int[maxLenght+1];
        for (var i =0;i< items.length;i++){
            newItems[items[i]] ++;
        }
        int k=0;
        for (var i=0;i< newItems.length;i++){
         for (var j =0;j<newItems[i];j++){
             items[k++] =i;
         }
        }
    }
}
