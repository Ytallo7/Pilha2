import java.util.Scanner;

import classe.Pilha;

public class EditorTexto {
    public static void main(String[] args) {
        Pilha<Character> texto = new Pilha(0);
        Scanner scanner = new Scanner(System.in);
        String entrada;

        System.out.println("Simples editor de texto. Digite 'BACKSPACE' para apagar o último caractere.");
        System.out.println("Pressione ENTER em uma linha vazia para ver o texto final e sair.");

        do {
            System.out.print("Digite um caractere ou 'BACKSPACE': ");
            entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("BACKSPACE")) {
                if (!texto.estaVazia()) {
                    char caractereRemovido = texto.desempilhar();
                    System.out.println("Caractere '" + caractereRemovido + "' removido.");
                } else {
                    System.out.println("Nenhum caractere para apagar.");
                }
            } else if (entrada.isEmpty()) {
                StringBuilder textoFinal = new StringBuilder();
                while (!texto.estaVazia()) {
                    textoFinal.insert(0, texto.desempilhar());
                }
                System.out.println("\nTexto final: " + textoFinal.toString());
                break;
            } else {
                for (char c : entrada.toCharArray()) {
                    texto.empilhar(c);
                    System.out.println("Caractere '" + c + "' adicionado.");
                }
            }
        } while (true);
        scanner.close();
    }
}