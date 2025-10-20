package org.example;

public class RedBlackTree<K extends Comparable<K>, V> {

    private static final boolean VERMELHO = true;
    private static final boolean PRETO = false;

    private No<K, V> raiz;

    public No<K, V> getRaiz() {
        return raiz;
    }

    private boolean isRed(No<K, V> no) {
        if (no == null) {
            return PRETO;
        }
        return no.cor == VERMELHO;
    }

    private boolean isBlack(No<K, V> no) {
        return !isRed(no);
    }

    private void rotateLeft(No<K, V> x) {
        No<K, V> y = x.direita;

        x.direita = y.esquerda;
        if (y.esquerda != null) {
            y.esquerda.pai = x;
        }

        y.pai = x.pai;

        if(x.pai == null) {
            this.raiz = y;
        } else if (x == x.pai.esquerda) {
            x.pai.esquerda = y;
        } else {
            x.pai.direita = y;
        }

        y.esquerda = x;
        x.pai = y;
    }

    private void rotateRight(No<K, V> y) {
        No<K, V> x = y.esquerda;

        y.esquerda = x.direita;
        if (x.direita != null) {
            x.direita.pai = y;
        }

        x.pai = y.pai;

        if(y.pai == null) {
            this.raiz = x;
        } else if (y == y.pai.esquerda) {
            y.pai.esquerda = x;
        } else {
            y.pai.direita = x;
        }

        x.direita = y;
        y.pai = x;
    }

    public V getValue(K key){
        No<K, V> current = this.raiz;

        while(current != null) {
            int compare = key.compareTo(current.chave);

            if (compare < 0) {
                current = current.esquerda;
            } else if (compare > 0) {
                current = current.direita;
            } else {
                return current.valor;
            }
        }
        return null;
    }

    public void put(K key, V value) {
        No<K, V> y = null;
        No<K, V> x = this.raiz;

        while(x != null) {
            y = x;
            int compare = key.compareTo(x.chave);

            if (compare < 0) {
                x = x.esquerda;
            } else if (compare > 0) {
                x = x.direita;
            } else {
                x.valor = value;
                return;
            }
        }

        No<K, V> novoNo = new No<K, V>(key, value, VERMELHO);
        novoNo.pai = y;

        if(y == null) {
            this.raiz = novoNo;
        } else if (novoNo.chave.compareTo(y.chave) < 0) {
            y.esquerda = novoNo;
        } else {
            y.direita = novoNo;
        }

        fixInsert(novoNo);
    }

    private void fixInsert(No novoNo) {

        while (isRed(novoNo.pai)) {
            No avo = novoNo.pai.pai;

            if (novoNo.pai == avo.esquerda) {
                No tio = avo.direita;

                if (isRed(tio)) {
                    novoNo.pai.cor = PRETO;
                    tio.cor = PRETO;
                    avo.cor = VERMELHO;
                    novoNo = avo;
                }
                else {
                    if (novoNo == novoNo.pai.direita) {
                        novoNo = novoNo.pai;
                        rotateLeft(novoNo);
                    }

                    novoNo.pai.cor = PRETO;
                    novoNo.pai.pai.cor = VERMELHO;
                    rotateRight(novoNo.pai.pai);
                }
            }

            else {
                No tio = avo.esquerda;
                if (isRed(tio)) {
                    novoNo.pai.cor = PRETO;
                    tio.cor = PRETO;
                    avo.cor = VERMELHO;
                    novoNo = avo;
                } else {
                    if (novoNo == novoNo.pai.esquerda) {
                        novoNo = novoNo.pai;
                        rotateRight(novoNo);
                    }

                    novoNo.pai.cor = PRETO;
                    novoNo.pai.pai.cor = VERMELHO;
                    rotateLeft(novoNo.pai.pai);
                }
            }
        }

        this.raiz.cor = PRETO;
    }

    public void printInOrder() {
        System.out.println("--- Impressão In-Order (Chave:Valor(Cor)) ---");
        inOrderTraversal(this.raiz);
        System.out.println("\n------------------------------------------------");
    }

    private void inOrderTraversal(No no) {
        if (no == null) {
            return;
        }
        inOrderTraversal(no.esquerda);
        System.out.print(no + "  ");
        inOrderTraversal(no.direita);
    }

}
