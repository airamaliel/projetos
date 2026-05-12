import java.util.ArrayList;
import java.util.Scanner;

class Pessoa {
    int codigo;
    String nome;
    double salario;

    public Pessoa(int codigo, String nome, double salario) {
        this.codigo = codigo;
        this.nome = nome;
        this.salario = salario;
    }

    public void mostrar() {
        String classificacao;

        if (salario >= 5000) {
            classificacao = "Salário ALTO";
        } else {
            classificacao = "Salário BAIXO";
        }

        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Salário: " + salario);
        System.out.println("Classificação: " + classificacao);
        System.out.println("--------------------------");
    }
}

public class CadastroPessoas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Pessoa> pessoas = new ArrayList<>();

        // Array simples de salários
        double[] salarios = new double[100];
        int contadorSalarios = 0;

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Listar pessoas");
            System.out.println("3 - Buscar pessoa por nome");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    System.out.print("Digite o código: ");
                    int codigo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Digite o nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Digite o salário: ");
                    double salario = scanner.nextDouble();

                    Pessoa p = new Pessoa(codigo, nome, salario);
                    pessoas.add(p);

                    // armazenar no array simples
                    salarios[contadorSalarios] = salario;
                    contadorSalarios++;

                    System.out.println("Pessoa cadastrada com sucesso!");
                    break;

                case 2:
                    System.out.println("\n=== LISTA DE PESSOAS ===");

                    if (pessoas.isEmpty()) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                    } else {
                        for (int i = 0; i < pessoas.size(); i++) {
                            pessoas.get(i).mostrar();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome para buscar: ");
                    String busca = scanner.nextLine();

                    boolean encontrou = false;

                    for (int i = 0; i < pessoas.size(); i++) {
                        if (pessoas.get(i).nome.equalsIgnoreCase(busca)) {
                            pessoas.get(i).mostrar();
                            encontrou = true;
                        }
                    }

                    if (!encontrou) {
                        System.out.println("Pessoa não encontrada.");
                    }
                    break;

                case 4:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 4);

        scanner.close();
    }
}