package LinearDataStructures.linkedList;

import java.util.Arrays;

public class LinkedList {
    private class Node{
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return ""+value;
        }
    }

    private Node first;
    private Node last;
    private int size;

    public void addFirst(int value){
        var node = getFirstNode(value);
        node.next=first;
        first=node;
        size++;
    }
    public void addLast(int value){
        var node = getFirstNode(value);
        last.next=node;
        last=node;
        size++;
    }
    public void deleteFirst(){
        if (first==last){
            first=null;
            last=null;
            size=0;
            return;
        }
        var next =first.next;
        first.next=null;
        first=next;
        size--;
    }
    public void deleteLast(){
        if (isEmpty())
            throw new IllegalArgumentException("Empty List");
        if (first==last){
            first=null;
            last=null;
            size=0;
            return;
        }
        var previous = getPrevious(last);
        last=previous;
        last.next=null;
        size--;

    }
    public  int indexOf(int value){
        int index =0;
        var current = first;
        while (current!=null){
            if (current.value == value)return index;
            index++;
            current=current.next;
        }
        return -1;
    }
    public boolean contaions(int value){
//        var current = first;
//        while (current!=null){
//            if (current.value == value)return true;
//            current=current.next;
//        }
//        return false;
        return indexOf(value) !=-1;
    }
    public void reverse(){
        if (isEmpty())
            throw new IllegalArgumentException("Empty List");
        if (first==last){
            return;
        }
        //[20 <-30->40->50]
        //               c   p   n
        //      n=p.next
        //      p.next=c
        var current = first;
        var previous=first.next;
        last=first;
        last.next=null;

        while (previous!=null){
            var next =previous.next;
            previous.next=current;

            current=previous;
            previous=next;
        }
        first=current;
    }

    public int[] toArray(){
        int [] items = new int[getSize()];
        int count=0;
        var current =first;
        while (current!=null){
            items[count++]=current.value;
            current=current.next;
        }
        return items;
    }

    public int getSize() {
        return size;
//        int count =0;
//        var current =first;
//        while (current!=null){
//            count++;
//            current=current.next;
//        }
//        return count;
    }
    public int getKthFromEnd(int distance){
        if (isEmpty())throw new IllegalArgumentException("Empty List");
        if (first==last) return first.value;
        var current =first;
        var next =first;
        for (var i=0;i<distance-1;i++){
         next=next.next;
         if (next==null)
             throw new IllegalArgumentException("out of range");
        }
        while (next!=last){
            current=current.next;
            next=next.next;
        }
        return current.value;
    }
    public void printMiddle(){
        //[20->30->40->50]
        if (isEmpty())throw new IllegalArgumentException("Empty List");
        var current =first;
        var next =first;
        while (current!=last && current.next!=last){
            current=current.next.next;
            next=next.next;
        }
        if (current==last)
            System.out.println(next.value);
        else
            System.out.println(next.value+","+current.value);
    }
    public boolean hasLoop(){
        if (isEmpty())throw new IllegalArgumentException("Empty List");
        var slow =first;
        var fast =first;
        while (fast!=null&& fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if (fast==slow)return true;
        }
        return false;
    }
    public LinkedList createWithLoop(){
        var linkedlist = new LinkedList();
        linkedlist.addLast(20);
        linkedlist.addLast(30);
        linkedlist.addLast(40);

        //getting reference
        var lastNode =linkedlist.last;
        linkedlist.addLast(30);
        linkedlist.addLast(40);
        //creating a loop
        linkedlist.last.next=lastNode;

        return linkedlist;

    }

    private Node getPrevious(Node node) {
        var current =first;
        while (current!=null){
            if (current.next==node) return current;
            current=current.next;
        }
        return null;
    }

    private Node getFirstNode(int value) {
        var node = new Node(value);
        if (isEmpty()){
            first=node;
            last=node;
        }
        return node;
    }

    private boolean isEmpty() {
        return first == null;
    }

    public void printList(){
        var list = toArray();
       System.out.println(Arrays.toString(list));
   }
    @Override
    public String toString() {
        return "" + first + "," + last;
    }
}
