import java.util.Scanner;
import classe.*;

public class VerificarBalanceamento {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma expressão matemática para verificar os parênteses: ");
        String expressao = scanner.nextLine();

        if (estaBalanceada(expressao)) {
            System.out.println("A expressão está balanceada.");
        } else {
            System.out.println("A expressão NÃO está balanceada.");
        }
        scanner.close();
    }

    public static boolean estaBalanceada(String expressao) {
        PilhaEncadeada<Character> pilha = new PilhaEncadeada<>();
        for (char c : expressao.toCharArray()) {
            if (c == '(') {
                pilha.empilha(c);
            } else if (c == ')') {
                if (pilha.estaVazia()) {
                    return false;
                }
                pilha.desempilha();
            }
        }
        return pilha.estaVazia();
    }
}