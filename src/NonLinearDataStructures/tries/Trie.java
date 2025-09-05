package NonLinearDataStructures.tries;

import java.util.*;

public class Trie {

    private class Node {
        private Character value;
        private final Map<Character, Node> children = new HashMap<>();
        private boolean isEndOfWord;

        public Node(Character value) {
            this.value = value;
        }

        private boolean hasChild(char ch) {
            return children.containsKey(ch);
        }

        private void addChild(char ch) {
            children.put(ch, new Node(ch));
        }

        private Node getChild(char ch) {
            return children.get(ch);
        }
        private Node[] getChildren(){
            return children.values().toArray(new Node[0]);
        }

        @Override
        public String toString() {
            return "" + value;
        }

        public boolean hasChildren() {
            return !children.isEmpty();
        }

        public void removeChild(char ch ) {
            children.remove(ch);
        }
    }

    private final Node root = new Node(' ');

    public void insert(String value) {
        var chars = value.toLowerCase().toCharArray();
        var current = root;
        for (var ch : chars) {
            if (!current.hasChild(ch))
                current.addChild(ch);
            current = current.getChild(ch);
        }
        current.isEndOfWord = true;
    }

    public boolean contains(String word) {
        if (word == null) throw new IllegalArgumentException("Empty Word");
        var current = root;
        for (var ch : word.toLowerCase().toCharArray()) {
            if (!current.hasChild(ch)) return false;
            current = current.getChild(ch);
        }
        return current.isEndOfWord;
    }
    public void traverse(){
      traverse(root);
    }
    private void traverse(Node root){
        System.out.println(root);

        for (var child:root.getChildren())
            traverse(child);
    }
    public void remove(String word){
          remove(word,root,0);
    }
    private void remove(String word,Node root,int index){
        if (index ==word.length()) {
            root.isEndOfWord=false;
            return;
        }
        var ch =word.charAt(index);
        var child = root.getChild(ch);
        if (child==null)return;

        remove(word, child,index+1);

        if (!child.hasChildren()&& !child.isEndOfWord){
            root.removeChild(ch);
        }
    }
    public List<String>findWords(String prefix){
        List<String>words = new ArrayList<>();
        var lastNode = getlastNode(prefix);
        findWords(lastNode,prefix,words);
        return words;
    }

    private void findWords(Node root, String prefix, List<String>words){
        if (root==null)return;
        if (root.isEndOfWord){
            words.add(prefix);
        }
        for (var child:root.getChildren())
            findWords(child,prefix+child.value,words);
    }
    private Node getlastNode(String prefix){
        if (prefix==null) return null;
        var current =root;
        for (var ch:prefix.toCharArray()){
            var child =current.getChild(ch);
            if (child==null)return null;
            current=child;
        }
        return current;
    }
    public boolean containsRecursive(String word){
        return containsRecursive(root,word,0);
    }
    private boolean containsRecursive(Node root,String word,int index){
        if (index==word.length())
            return root.isEndOfWord;
        if (root==null)return false;

        var ch= word.charAt(index);
        var child =root.getChild(ch);
        if (child==null) return false;

       return containsRecursive(child,word,index+1);
    }
   public int countWords(){
        return countWords(root);
   }
    private int countWords(Node root){
        int count=0;
        if (root.isEndOfWord)
            count++;
      for (var child:root.getChildren()){
          count +=countWords(child);
      }
      return count;
    }
    public void printWords(){
        printWords(root,"");
    }
    private void printWords(Node root,String word){
        if (root.isEndOfWord)
            System.out.println(word);
        for (var child:root.getChildren()){
            printWords(child,word+child.value);
        }
    }

    /***
     * algo of finding longestCommonPrefix is by adding all this items into a trie then we work down the trie
     * when we find a Node with more than one child  thats where deviation happen and hence the longest Prefix
     * eg can and care deviate at a being having n and r as children
     * the one scenario to account is when nodes has one child and they don't deviate so eg can and canada the longest
     * prefix is can so when including this prefix should be less the maxchars thats is smallest length of the a word inside  this array
     * @param words
     * @return
     */
    public String longestCommonPrefix(String [] words){
        if (words==null)
            return "";
       var trie = new Trie();
       for (var word:words)
           trie.insert(word);
       var current =trie.root;
       var prefix = new StringBuilder();
       var maxChars =shortestWord(words).length();
       while (prefix.length() <maxChars){
        var children =current.getChildren();
        if (children.length != 1)break;
        current=children[0];
        prefix.append(current.value);
       }
       return prefix.toString();
    }

    private String shortestWord(String [] words){
        var shortest =words[0];
        for (var i=0;i<words.length;i++){
            if (words[i].length()<shortest.length())
                shortest=words[i];
        }
        return shortest;
    }

}
