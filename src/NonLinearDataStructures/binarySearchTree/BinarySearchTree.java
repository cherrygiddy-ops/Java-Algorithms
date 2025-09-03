package NonLinearDataStructures.binarySearchTree;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {

    private class Node{
        private int value;
        private Node leftChild;
        private Node rightChild;

        public Node(int value) {
            this.value = value;
        }
    }

    private Node root;
    private int size;
    public void insert(int value){
    var node = new Node(value);
    if (root==null){
        root=node;
        size++;
        return;
    }
    var current = root;
    while (true) {
        if (current.value > value) {
            if (current.leftChild==null){
            current.leftChild = node;
            size++;
            return;
            }
            current = current.leftChild;
        }else if (current.value < value){
            if (current.rightChild==null){
              current.rightChild = node;
              size++;
              return;
            }
            current = current.rightChild;
        }
        }
    }
    public boolean contains(int value){
        var current = root;
        if (current==null)return false;
        while (current!=null){
            if (current.value==value)return true;
            if (current.value >value){
                current=current.leftChild;
            }else
                current=current.rightChild;
        }
        return false;
    }
    public void traversePreOrder(){
        traversePreOrder(root);
    }

    private void traversePreOrder(Node root) {
        //R,L,Ri
        if (root==null)
            return;
        System.out.println(root.value);
        traversePreOrder(root.leftChild);
        traversePreOrder(root.rightChild);
    }
    public void traverseLevelOrder(){
        for (var i=0;i<=getHeight();i++){
            for (var nodes:getNodesAtDistance(i))
                System.out.println(nodes);
        }
    }
    public int size(){
        return size;
    }
    public int countLeaves(){
        return countLeaves(root);
    }
    private int countLeaves(Node root){
        if (root==null) return 0;
        if (isLeafNode(root))
            return 1;
        return countLeaves(root.leftChild) + countLeaves(root.rightChild);
    }
    public int max(){
       return max(root);
    }
    private int max( Node root){
        if ( root==null)return -1;
        if (root.rightChild==null)
            return root.value;
        return max(root.rightChild);
    }
    public boolean containsUsingRecursion(int value){
        return containsUsingRecursion(root,value);
    }
    private boolean containsUsingRecursion(Node root,int value){
      if (root==null)return false;
      if (root.value==value)return true;
      if (root.value >value)
          return containsUsingRecursion(root.leftChild,value);
      else
          return containsUsingRecursion(root.rightChild,value);
    }
    public boolean areSibling(int a,int b){
     return areSibling(root,a,b);
    }
    private boolean areSibling(Node root,int a,int b){
    if ( root==null)return false;
    if (root.leftChild==null || root.rightChild==null) return false;
    if (root.leftChild.value==a && root.rightChild.value==b || root.leftChild.value==b && root.rightChild.value ==a)return true;
    return areSibling(root.leftChild,a,b) || areSibling(root.rightChild,a,b);
    }
    public List<Integer> getAncestors(int value){
     List<Integer> list = new ArrayList<>();
     getAncestors(root,value,list);
     return list;
    }
    private boolean getAncestors(Node root,int value,List<Integer>list){
        if (root==null)
            return false;
      if (root.value ==value)return true;
      if (getAncestors(root.leftChild,value,list) || getAncestors(root.rightChild,value,list))
      {
          list.add(root.value);
          return true;
      }
      return false;
    }
    public boolean isBalanced(){
      return isBalanced(root);
    }
    private boolean isBalanced(Node root){
        if (root==null) return true;
        var balanceFactor = getHeight(root.leftChild)-getHeight(root.rightChild);
     return Math.abs(balanceFactor) <=1 && isBalanced(root.leftChild)&&isBalanced(root.rightChild);
    }
    public boolean isPerfect() {
        return size() == (Math.pow(2, getHeight() + 1) - 1);
    }
    public int getHeight(){
        return getHeight(root);
    }

    private int getHeight(Node root) {
        if (root==null) return -1;
        if (isLeafNode(root))
            return 0;
        return 1 + Math.max(getHeight(root.leftChild),getHeight(root.rightChild));
    }
    public boolean isBST(){
        return isBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }
    private boolean isBST(Node root,int min,int max){
        //left<Node>right
        if (root==null) return true;
        if(root.value < min || root.value>max)
              return false;
       return isBST(root.leftChild,min,root.value-1) &&
        isBST(root.rightChild,root.value+1,max);
    }
    public boolean areEqual(BinarySearchTree other){
        if (other==null)return false;
        return areEqual(root,other.root);
    }
    private boolean areEqual(Node root,Node other){
       if (root==null && other==null) return true;
       if (root!=null && other!=null)
            return root.value == other.value &&
                    areEqual(root.leftChild, other.leftChild) &&
                    areEqual(root.rightChild, other.rightChild);

       return false;
    }
    //O(log n) ->going to the left most tree only
    public int getMinimumForBinarySearchTree(){
        if ( root==null) throw new IllegalArgumentException("Empty Tree");
        var current = root;
        var last = current;
        while (current!=null){
            last=current;
            current=current.leftChild;
        }
        return last.value;
    }
    public int getMinimumForBinaryTree(){
        return getMinimumForBinaryTree(root);
    }
    //O(n) ->since we have to traverse the entire tree just to find the minimum
    private int getMinimumForBinaryTree(Node root) {
        if (root==null)
            return -1;
        if (isLeafNode(root))
            return root.value;

        int left = getMinimumForBinaryTree(root.leftChild);
        int right = getMinimumForBinaryTree(root.rightChild);
        return Math.min(Math.min(left, right),root.value);

    }
    private static boolean isLeafNode(Node root) {
        return root.leftChild == null && root.rightChild == null;
    }
    public  List<Integer> getNodesAtDistance(int distance){
        List<Integer>list = new ArrayList<>();

        getNodesAtDistance(root,distance,list);
       // System.out.println(list);
        return list;
    }
    private void getNodesAtDistance(Node root, int distance, List<Integer>list){
        if (root==null)throw  new IllegalArgumentException();
        if (distance == 0) {
            list.add(root.value);
           return;
        }

        getNodesAtDistance(root.leftChild,distance-1,list);
        getNodesAtDistance(root.rightChild,distance-1,list);
    }
    public void swapRoots() {
        swapRoots(root);
    }
    private void swapRoots(Node root) {
        var temp = root.leftChild;
        root.leftChild=root.rightChild;
        root.rightChild=temp;
    }
}
