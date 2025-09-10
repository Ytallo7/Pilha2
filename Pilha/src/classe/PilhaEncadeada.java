package classe;

public class PilhaEncadeada<T> {

    private Node<T> topo;
    private int tamanho;

    private static class Node<T> {
        T dado;
        Node<T> proximo;

        Node(T dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }

    public PilhaEncadeada() {
        this.topo = null;
        this.tamanho = 0;
    }

    public void empilha(T elemento) {
        Node<T> novoNode = new Node<>(elemento);
        novoNode.proximo = topo;
        topo = novoNode;
        tamanho++;
    }

    public T desempilha() {
        if (estaVazia()) {
            System.out.println("Pilha vazia! Não é possível desempilhar.");
            return null;
        }
        T dado = topo.dado;
        topo = topo.proximo;
        tamanho--;
        return dado;
    }

    public T topo() {
        if (estaVazia()) {
            return null;
        }
        return topo.dado;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public int tamanho() {
        return tamanho;
    }
}