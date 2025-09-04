package NonLinearDataStructures.heap;

import java.util.Arrays;

public class MaxHeap {
    private int [] items = new int[6];
    private int count;

    public void insert(int value){
        if (isFUll())throw  new IllegalArgumentException("Arrays is Full");
        items[count++]=value;

        bubbleUp();

    }

    public boolean isFUll() {
        return items.length == count;
    }


    public int remove(){
        if (isEmpty())throw new IllegalArgumentException("Empty Heap");
        var lastItem =items[0];
        items[0]=items[--count];

        bubbleDown();

        return lastItem;
   }

    public boolean isEmpty() {
        return count==0;
    }

    private void bubbleDown() {
        var index =0;
        while (index <= count && !isValidParent(index)){
            swap(index, largerChildIndex(index));
            index= largerChildIndex(index);
        }
    }

    private void bubbleUp() {
        int index =  count-1;
        while (index >0 && items[index] > parent(index)) {
                swap(parentIndex(index), index);
                index = parentIndex(index);
        }
    }
    private boolean isValidParent(int index) {
        if (!hasLeftChild(index))
            return true;
        if (!hasRightChild(index))
            return items[index]>=leftChild(index);
        return items[index]>=leftChild(index) && items[index]>=rightChild(index);
    }

    private int largerChildIndex(int index) {
        if (!hasLeftChild(index))
            return index;
        if (!hasRightChild(index))
            return leftIndex(index);
        return leftChild(index)>rightChild(index)?leftIndex(index):rightIndex(index);
    }

    private boolean hasRightChild(int index) {
        return rightIndex(index) <= count;
    }

    private boolean hasLeftChild(int index) {
        return leftIndex(index) <=count;
    }


    private int parent(int index) {
        return items[parentIndex(index)];
    }

    private int parentIndex(int index){
        return (index-1)/2;
    }
    private int leftChild(int index){
        return items[leftIndex(index)];
    }
    private int rightChild(int index){
        return items[rightIndex(index)];
    }
    private int leftIndex(int index){
        return index *2 +1;
    }
    private int rightIndex(int index){
        return index *2 +2;
    }
    private void swap(int index1,int index2){
        var temp =items[index1];
        items[index1]=items[index2];
        items[index2]=temp;
    }
    public int getMax(){
        return items[0];
    }

    @Override
    public String toString() {
        return "" + Arrays.toString(items) ;
    }
}
