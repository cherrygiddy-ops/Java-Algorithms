package LinearDataStructures.Hashtables;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class RepeatedChar {
    private static Map<Character,Integer>map= new HashMap<>();
    private static Set<Character> set = new HashSet<>();
    public static char findNonRepeat(String value){
        if (value==null)throw new IllegalArgumentException("EMPTY STRING");
        var chars =value.toCharArray();
        for (var ch:chars){
            var count = map.getOrDefault(ch, 0);
             map.put(ch,count+1);
        }
        for (var ch:chars){
            if (map.get(ch)==1)
                return ch;
        }
        return Character.MIN_VALUE;
    }
    public static char findRepeat(String value){
        if (value==null)throw new IllegalArgumentException("EMPTY STRING");
        var chars =value.toCharArray();
        for (var ch:chars){
            if (set.contains(ch))return ch;
            set.add(ch);
        }
        return Character.MIN_VALUE;
    }
    public static int hash(String value){
        int hash =0;
        for (var ch:value.toCharArray())
            hash +=ch;
        return hash;
    }
}
