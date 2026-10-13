import java.util.Objects;

public class TreeClass<E extends Comparable<E>> {
    private Node<E> root;
    private boolean added;

    public TreeClass() {
        root = null;
        added = false;
    }

    public boolean add(E data) {
        Objects.requireNonNull(data, "Data cannot be null.");
        added = false;
        root = addRecursive(new Node<E>(data), root);
        return added;
    }

    private Node<E> addRecursive(Node<E> newNode, Node<E> currentNode) {
        if(currentNode == null) {
            added = true;
            return newNode;
        }

        int comparison = newNode.compareTo(currentNode);

        if(comparison < 0) {
            currentNode.left =  addRecursive(newNode, currentNode.left);
        }
        else if(comparison > 0) {
            currentNode.right = addRecursive(newNode, currentNode.right);
        }

        return currentNode;
    }

    public String inOrderTraversal() {
            return inOrderTraversalRecursive(root);
    }

    private String inOrderTraversalRecursive(Node<E> currentNode) {
        if(currentNode==null) {
            return "";
        } else {
            return inOrderTraversalRecursive(currentNode.left)+" " + currentNode.data +" "+ inOrderTraversalRecursive(currentNode.right);
        }
    }

    private class Node<E extends Comparable<E>> implements Comparable<Node<E>> {
        E data;
        Node<E> left;
        Node<E> right;

        Node(E data){
            this.data = data;
            this.left = null;
            this.right = null;
        }

        @Override
        public int compareTo(Node<E> other){
            return this.data.compareTo(other.data);
        }
    }

}