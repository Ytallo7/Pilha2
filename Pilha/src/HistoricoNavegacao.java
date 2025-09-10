import java.util.Scanner;

import classe.Pilha;

public class HistoricoNavegacao {
    public static void main(String[] args) {
        final Pilha<Integer> historico = new Pilha(0);
        Scanner scanner = new Scanner(System.in);
        String comando;

        System.out.println("Bem-Vindo ao histórico de navegação. Digite 'SAIR' para terminar.");
        System.out.println("Para voltar, digite 'VOLTAR'.");

        do {
            System.out.print("Digite o número do site ou o comando: ");
            comando = scanner.nextLine();

            if (comando.equalsIgnoreCase("SAIR")) {
                System.out.println("Encerrando o histórico de navegação.");
                break;
            }
            else if (comando.equalsIgnoreCase("VOLTAR")) { 
                if (!historico.estaVazia()) {
                    int siteAnterior = historico.desempilhar();
                    System.out.println("Voltando para o site: " + siteAnterior);
                } else {
                    System.out.println("Não há sites anteriores para voltar.");
                }
            } else {
                try {
                    int site = Integer.parseInt(comando);
                    historico.empilhar(site);
                    System.out.println("Navegando para o site: " + site);
                } catch (NumberFormatException e) {
                    System.out.println("Comando inválido. Por favor, digite um número, 'VOLTAR' ou 'SAIR'.");
                }
            }
        } while (true);
        scanner.close();
    }
}