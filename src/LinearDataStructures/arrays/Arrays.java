package LinearDataStructures.arrays;

public class Arrays {
    private int[] items = new int[4];
    private int count;

    public void add(int item) {
        if (this.count >= this.items.length) {
            this.resizeArray();
        }

        this.items[this.count++] = item;
    }

    public void removeItem(int item) {
        int index = this.indexOf(item);
        this.items[index] = 0;
        this.shiftItemsToFillSpace(index);
        --this.count;
    }

    public void getSize() {
        System.out.println(this.count);
    }

    public int indexOf(int item) {
        for(int i = 0; i < this.count; ++i) {
            if (this.items[i] == item) {
                return i;
            }
        }

        throw new IllegalArgumentException("can not find the number in the list");
    }

    public int max(){
        int max =0;
        for (var i =0;i< count;i++){
            if (items[i]>max)
                max=items[i];
        }
        return  max;
    }
    public int[] commonItems(int[] other){
        int [] commonItems = new int[count*2];
        int index=0;
        for (int i =0;i< items.length;i++){
            for (int j=0;j<other.length;j++){
                if (items[i]==other[j]) {
                    commonItems[index] = items[i];
                    index++;
                }
            }
        }
        return commonItems;
    }
    public void reverse(){
        int [] reversedArray = new int[count];
        int index=0;
        for (int i =count-1;i>=0;i--){
            reversedArray[index]=items[i];
            index++;
        }
        System.out.println(java.util.Arrays.toString(reversedArray));
    }
    public void insertAt(int item, int index){
        if (index > items.length || index < 0)
            throw new IllegalArgumentException("invalid index passed");
        for (var i=count-1;i>=index;i--){
            if (count>=items.length)
                resizeArray();
            items[i+1]=items[i];
        }
        items[index]=item;
    }
    private void shiftItemsToFillSpace(int index) {
        for(int i = index; i < this.count; ++i) {
            this.items[i] = this.items[i + 1];
            ++index;
        }

    }

    private void resizeArray() {
        int[] newArray = new int[this.count * 2];
        if (this.count >= 0) {
            System.arraycopy(this.items, 0, newArray, 0, this.count);
        }

        this.items = newArray;
    }

    public void printArray() {
//        for(int i = 0; i < this.count; ++i) {
//            System.out.println(this.items[i]);
//        }
        System.out.println(java.util.Arrays.toString(items));

    }
}
