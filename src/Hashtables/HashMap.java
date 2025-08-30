package Hashtables;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class HashMap {
    private class Entry{
        private int key;
        private String value;

        public Entry(int key, String value) {
            this.key = key;
            this.value = value;
        }

        @Override
        public String toString() {
            return "Entry{" +
                    "key=" + key +
                    ", value='" + value + '\'' +
                    '}';
        }
    }

    private final LinkedList<Entry>[] entries = new LinkedList[5];



    public void put(int key,String value) {
        var entry = getEntry(key);
        if (entry !=null){
            entry.value=value;
            return;
        }

       getOrCreateBucket(key).add(new Entry(key, value));
    }

    private LinkedList<Entry> getOrCreateBucket(int key) {
        var index = hash(key);

        if (entries[index] == null)
            entries[index] = new LinkedList<>();
        return entries[index];
    }

    public String get(int key){
        var entry =getEntry(key);
        if (entry==null)throw new IllegalArgumentException("can not find entry");
        return entry.value;
    }
    public void remove(int key){
       var entry =getEntry(key);
       if (entry==null)throw new IllegalArgumentException("can not find entry");
       getBucket(key).remove(entry);
    }

    private LinkedList<Entry> getBucket(int key) {
        var index = hash(key);
        return entries[index];
    }
    private Entry getEntry(int key){
       var bucket = getBucket(key);
       if (bucket !=null){
           for (var entry:bucket){
              if (entry.key==key)
                  return entry;
           }
       }
       return null;
    }

    private int hash(int key){
        return key % entries.length;
    }
    public void printMap(){
        for (var item:entries){
            System.out.println(item);
        }
    }
}
