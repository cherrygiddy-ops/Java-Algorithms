package LinearDataStructures.Hashtables;

import java.util.Arrays;

public class HashMapWithLinearProbing {


    private class Entry {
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

    private final Entry [] entries = new Entry[6];
    private int count;

    public void put(int key,String value){
       var entry =getEntry(key);
       if (entry !=null){
           entry.value=value;
           return;
       }
      if (isFull()) throw  new IllegalArgumentException("Array full");

      entries[getIndex(key)]=new Entry(key, value);
      count++;
    }
   public String get(int key){
        var entry =getEntry(key);
        if (entry!=null){
            return entry.value;
        }
        return null;
   }
   public void remove(int key){
        var entry = getEntry(key);

        if (entry != null ) {
            entries[getIndex(key)] = null;
            count--;
        }
    }
    public int getSize(){
        return count;
    }
    private boolean isFull() {
        return count >= entries.length;
    }
    private Entry getEntry(int key){
        var index = getIndex(key);
        return index >=0?entries[index]:null;
    }
    private int getIndex(int key){
        var steps =0;
        //keep looking until find empty slot or slot with same key
        //step should be within the table size
        while (steps <entries.length){
           var index= index(key,steps);
           var entry=entries[index];
           if (entry==null|| entry.key==key)return index;
           steps++;
        }
        return -1;
    }
    private int index( int key,int i){
        return (hash(key)+i)%entries.length;
    }


    private int hash(int key){
        return key % entries.length;
    }

    @Override
    public String toString() {
        return "HashMapWithLinearProbing{" +
                "entries=" + Arrays.toString(entries) +
                ", count=" + count +
                '}';
    }
    public void printMap() {
        for (var item:entries)
            System.out.println(item);
    }
}
