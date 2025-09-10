import java.util.Scanner;
import classe.*;

public class DesfazerUndo {

 public static void main(String[] args) {
        final Pilha<Integer> comandos = new Pilha(0);
        Scanner scanner = new Scanner(System.in);
        String entrada;

        System.out.println("Simulador de 'Desfazer'. Digite 'SAIR' para terminar.");
        System.out.println("Para desfazer, digite 'DESFAZER'.");

        do {
            System.out.print("Digite um comando (número) ou 'DESFAZER': ");
            entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("SAIR")) {
                System.out.println("Encerrando o programa.");
                break;
            } else if (entrada.equalsIgnoreCase("DESFAZER")) {
                if (!comandos.estaVazia()) {
                    int ultimoComando = comandos.desempilhar();
                    System.out.println("Desfeito o comando: " + ultimoComando);
                } else {
                    System.out.println("Nada para desfazer.");
                }
            } else {
                try {
                    int comando = Integer.parseInt(entrada);
                    comandos.empilhar(comando);
                    System.out.println("Comando " + comando + " executado.");
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida. Digite um número, 'DESFAZER' ou 'SAIR'.");
                }
            }
        } while (true);
        scanner.close();
    }
}