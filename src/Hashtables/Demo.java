package Hashtables;

import java.util.Map;

public class Demo {
    public static void show(){
        var map = new HashMapWithLinearProbing();
        map.put(5,"a");
        map.put(10,"b");
        map.put(6,"a");
        map.put(7,"f");
        map.put(8,"a");
        map.put(9,"f");
        map.put(11,"f");
       map.printMap();
    }
}
