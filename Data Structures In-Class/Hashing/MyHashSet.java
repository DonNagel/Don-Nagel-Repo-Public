package Hashing;

public class MyHashSet<E> {
    private Node<E>[] set;

    public MyHashSet(int size) {
        set = new Node[size];
    }

    public MyHashSet() {
        this(10);
    }

    public boolean add(E value) {
        int index = findPosition(value);
        if(set[index] == null) {
            set[index] = new Node<E>(value);
            return true;
        } else {
            Node<E> currentNode = set[index];
            while (currentNode.next != null) {
                if(currentNode.data.equals(value)) {
                    return false;
                }

                currentNode=currentNode.next;
            }

            currentNode.next = new Node<E>(value);
            return true;
        }
    }

    public boolean contains(E value) {
        int index = findPosition(value);
        if(set[index] == null) {
            return false;
        } else {
            Node<E> currentNode = set[index];
            while (currentNode.next != null) {
                if(currentNode.data.equals(value)) {
                    return true;
                }
                currentNode=currentNode.next;
            }
            return false;
        }
    }

    private int findPosition(E value) {
        return Math.abs(value.hashCode() % set.length);
    }

    private class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data=data;
            this.next=null;
        }
    }
}
