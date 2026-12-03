package br.unisul.mercadao.structure;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Pilha (LIFO): o último elemento empilhado é o primeiro a ser desempilhado.
*/
public class Pilha<T> implements Iterable<T> {

    private static class No<T> {
        private final T valor;
        private final No<T> abaixo;

        private No(T valor, No<T> abaixo) {
            this.valor = valor;
            this.abaixo = abaixo;
        }
    }

    private static class Iterador<T> implements Iterator<T> {
        private No<T> atual;

        private Iterador(No<T> topo) {
            this.atual = topo;
        }

        @Override
        public boolean hasNext() {
            return atual != null;
        }

        @Override
        public T next() {
            if (atual == null) {
                throw new NoSuchElementException();
            }
            T valor = atual.valor;
            atual = atual.abaixo;
            return valor;
        }
    }

    private No<T> topo;
    private int tamanho;

    public void empilhar(T valor) {
        topo = new No<>(valor, topo);
        tamanho++;
    }

    public T desempilhar() {
        if (topo == null) {
            throw new IllegalStateException("Pilha vazia");
        }
        T valor = topo.valor;
        topo = topo.abaixo;
        tamanho--;
        return valor;
    }

    public T espiar() {
        return topo == null ? null : topo.valor;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterador<>(topo);
    }
}
