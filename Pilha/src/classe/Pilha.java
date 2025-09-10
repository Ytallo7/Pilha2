package classe;

public class Pilha<T> {
    private T[] elementos;
    private int topo;
    private int capacidade;

    @SuppressWarnings("unchecked")
    public Pilha(int capacidade) {
        this.capacidade = capacidade;
        this.elementos = (T[]) new Object[capacidade];
        this.topo = -1;
    }

    public void empilhar(T elemento) {
        if (estaCheia()) {
            System.out.println("Pilha cheia! Não é possível empilhar.");
            return;
        }
        elementos[++topo] = elemento;
    }

    public T desempilhar() {
        if (estaVazia()) {
            System.out.println("Pilha vazia! Não é possível desempilhar.");
            return null;
        }
        return elementos[topo--];
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public boolean estaCheia() {
        return topo == capacidade - 1;
    }

    public T topo() {
        if (estaVazia()) {
            return null;
        }
        return elementos[topo];
    }

    public int tamanho() {
        return topo + 1;
    }
}