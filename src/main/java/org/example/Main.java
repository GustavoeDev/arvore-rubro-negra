package org.example;

public class Main {
    public static void main(String[] args) {
        RedBlackTree<Integer, String> rbt = new RedBlackTree<>();

        System.out.println("Inserindo 10, 20, 30... (o 'pior caso' de uma BST)");

        rbt.put(10, "Dez");

        rbt.put(20, "Vinte");

        rbt.put(30, "Trinta");

        System.out.println("Raiz após inserir 10, 20, 30: " + rbt.getRaiz());
        rbt.printInOrder();

        System.out.println("Inserindo 40, 50, 25...");

        rbt.put(40, "Quarenta");

        rbt.put(50, "Cinquenta");

        rbt.put(25, "Vinte e Cinco");

        System.out.println("Raiz após inserir todos: " + rbt.getRaiz());
        rbt.printInOrder();

        System.out.println("\nBuscando chaves...");
        System.out.println("Chave 25: " + rbt.getValue(25));
        System.out.println("Chave 99: " + rbt.getValue(99));
        System.out.println("Chave 30: " + rbt.getValue(30));
    }
}