package org.example;

public class No<K, V> {
    K chave;
    V valor;
    No<K, V> esquerda;
    No<K, V> direita;
    No<K, V> pai;
    boolean cor;

    public No(K chave, V valor, boolean cor) {
        this.chave = chave;
        this.valor = valor;
        this.cor = cor;
        this.esquerda = null;
        this.direita = null;
        this.pai = null;
    }

    @Override
    public String toString() {
        String str = (this.cor) ? "RED" : "BLACK";
        return this.chave + ":" + this.valor + str;
    }

}
