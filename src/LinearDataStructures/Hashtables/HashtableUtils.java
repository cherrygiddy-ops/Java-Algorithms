package LinearDataStructures.Hashtables;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class HashtableUtils {
    private static Map<Integer,Integer>map= new HashMap<>();
    private static Set<Integer>set = new HashSet<>();
    public static int mostFrequent(int [] items){
        for (var num:items) {
            var count = map.getOrDefault(num, 0);
            map.put(num,count+1);
        }
        var max = 0;
        int result=0;
        for (var num:items){
            if (map.get(num)>max) {
                result = num;
                max= map.get(num);
            }
        }
        return result;
    }
    public static int countPairsWithDiff(int [] items,int difference){
        int count=0;
      for (var num:items)
          set.add(num);
      for (var num:items){
          if (set.contains(num+difference))
             count++;
          if (set.contains(num-difference))
              count++;
          set.remove(num);
      }
      return count;
    }
    public static void twoSum(int [] items,int target){
     for (int i=0;i<items.length;i++){
         map.put(items[i],i);
     }
        for (int i=0;i<items.length;i++){
           if (map.containsKey(target-items[i])) {
               var index = map.get(target - items[i]);
               System.out.println(i+","+index);
           }
        }
    }
}
