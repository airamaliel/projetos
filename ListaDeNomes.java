import java.util.ArrayList;
import java.util.Scanner;

public class ListaDeNomes {

    public static void main(String[] args) {

        ArrayList<String> nomes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n===| MENU |===\n");
            System.out.println("1 - Adicionar nome:");
            System.out.println("2 - Remover nome:");
            System.out.println("3 - Listar nomes:");
            System.out.println("0 - Sair:");
            System.out.print("\nEscolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o nome para adicionar: ");
                    String nomeAdicionar = scanner.nextLine();
                    nomes.add(nomeAdicionar);
                    System.out.println("Nome adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o nome para remover: ");
                    String nomeRemover = scanner.nextLine();

                    boolean removido = false;

                    for (int i = 0; i < nomes.size(); i++) {
                        if (nomes.get(i).equalsIgnoreCase(nomeRemover)) {
                            nomes.remove(i);
                            removido = true;
                            break;
                        }
                    }

                    if (removido) {
                        System.out.println("Nome removido com sucesso!");
                    } else {
                        System.out.println("Nome não encontrado na lista.");
                    }
                    break;

                case 3:
                    System.out.println("\n---| Lista de Nomes |---\n");
                    if (nomes.isEmpty()) {
                        System.out.println("Lista vazia.");
                    } else {
                        for (int i = 0; i < nomes.size(); i++) {
                            System.out.println((i + 1) + " - " + "| " + nomes.get(i) + " |");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}