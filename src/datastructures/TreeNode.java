package datastructures;

public class TreeNode<E> {
    private E item = null;
    private TreeNode<E> parent = null;
    private TreeNode<E> left = null;
    private TreeNode<E> right = null;

    public TreeNode(E element) { // constructor for a new tree
        item = element;
    }

    public TreeNode(E element, TreeNode<E> leftChild, TreeNode<E> rightChild) {
        item = element;
        left = leftChild;
        right = rightChild;
        if (left!=null)leftChild.parent = this;
        if (right!=null)rightChild.parent = this;
    }
    public boolean isRoot() {
        return this.parent == null;
    }

    public TreeNode<E> getRoot() {
        TreeNode<E> node = this; //current tree
        while (!node.isRoot())
            node = node.parent;
        return node;
    }

}
