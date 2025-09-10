import java.util.Scanner;
import classe.*;
public class Reverte {

    public static void main(String[] args) {
        PilhaEncadeada<Character> pilha = new PilhaEncadeada<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma frase para ser invertida: ");
        String fraseOriginal = scanner.nextLine();

        for (int i = 0; i < fraseOriginal.length(); i++) {
            pilha.empilha(fraseOriginal.charAt(i));
        }

        StringBuilder fraseInvertida = new StringBuilder();
        while (!pilha.estaVazia()) {
            fraseInvertida.append(pilha.desempilha());
        }

        System.out.println("Frase original: " + fraseOriginal);
        System.out.println("Frase invertida: " + fraseInvertida.toString());
        scanner.close();
    }
}
