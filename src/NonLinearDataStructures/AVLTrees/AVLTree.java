package NonLinearDataStructures.AVLTrees;

public class AVLTree {
    private class AVLNode{
        private int value;
        private int height=0;
        private AVLNode leftChild;
        private  AVLNode rightChild;

        public AVLNode(int value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return "" + value ;
        }
    }
    private AVLNode root;
    public void  insert(int value){
        root=insert(root,value);
    }
    private AVLNode insert(AVLNode root,int value){
        if (root==null)
            return new AVLNode(value);
        if (value <root.value)
            root.leftChild=insert(root.leftChild,value);
        else
            root.rightChild =insert(root.rightChild, value);
        resetHeight(root);
        root=balance(root);
        return root;
    }

    public boolean isBalanced(){
        return isBalanced(root);
    }
    private boolean isBalanced(AVLNode root){
        if (root==null) return true;
     return Math.abs(getBalanceFactor(root)) <= 1 && isBalanced(root.leftChild) &&isBalanced(root.rightChild);
    }
    public boolean isPerfect(){
        return size() == (Math.pow(2, height(root) + 1) - 1);
    }
    private int size() {
        return size(root);
    }
    private int size(AVLNode root) {
        if (root==null)return 0;
        if (isLeafNode(root))return 1;
        return 1+size(root.leftChild)+size(root.rightChild);
    }

    private boolean isLeafNode(AVLNode node) {
        return node.leftChild==null && node.rightChild==null;
    }

    private AVLNode balance(AVLNode node) {
        if (isLeftHeavy(node)){
           if (getBalanceFactor(node.leftChild)<0)
              node.leftChild= leftRotate(node.leftChild);
          node= rightRotate(node);
           }
        else if (isRightHeavy(node)) {
           if (getBalanceFactor(node.rightChild) >0)
              node.rightChild= rightRotate(node.rightChild);
           node= leftRotate(node);
        }
        return node;
    }
    private AVLNode leftRotate(AVLNode root){
        var newRoot = root.rightChild;
        root.rightChild=newRoot.leftChild;
        newRoot.leftChild=root;

        resetHeight(root);
        resetHeight(newRoot);

        return newRoot;
    }
    private AVLNode rightRotate(AVLNode root){
        var newRoot = root.leftChild;
        root.leftChild=newRoot.rightChild;
        newRoot.rightChild=root;

        resetHeight(root);
        resetHeight(newRoot);

        return newRoot;
    }

    private void resetHeight(AVLNode node) {
        node.height =Math.max(height(node.leftChild),height(node.rightChild))+1;
    }

    private boolean isRightHeavy(AVLNode root) {
        return getBalanceFactor(root) < -1;
    }

    private boolean isLeftHeavy(AVLNode root) {
        return getBalanceFactor(root) > 1;
    }

    private int getBalanceFactor(AVLNode node) {
        return node==null?0: height(node.leftChild)-height(node.rightChild);
    }

    private int height(AVLNode node){
        //return 1+Math.max(height(node.leftChild),height(node.rightChild));
        if (node !=null)
            return node.height;
        return -1;
    }
}
