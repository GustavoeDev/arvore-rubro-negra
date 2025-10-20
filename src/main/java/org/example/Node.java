package org.example;

public class Node<K, V> {
    K key;
    V value;
    Node<K, V> left;
    Node<K, V> right;
    Node<K, V> parent;
    boolean color;

    public Node(K key, V value, boolean color) {
        this.key = key;
        this.value = value;
        this.color = color;
        this.left = null;
        this.right = null;
        this.parent = null;
    }

    @Override
    public String toString() {
        String str = (this.color) ? "RED" : "BLACK";
        return this.key + ":" + this.value + str;
    }

}
