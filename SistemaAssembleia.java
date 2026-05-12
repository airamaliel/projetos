import java.util.ArrayList;
import java.util.Scanner;

class Votante {
    String nome;
    String cidade;
    int idade;
    String voto;

    public Votante(String nome, String cidade, int idade, String voto) {
        this.nome = nome;
        this.cidade = cidade;
        this.idade = idade;
        this.voto = voto;
    }
}

public class SistemaAssembleia {

    static ArrayList<Votante> votantes = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE VOTAÇÃO ===");
            System.out.println("1 - Registrar voto");
            System.out.println("2 - Ver resultados");
            System.out.println("3 - Listar votantes");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = lerInt(scanner);

            switch (opcao) {
                case 1:
                    registrarVoto(scanner);
                    break;
                case 2:
                    mostrarResultados();
                    break;
                case 3:
                    listarVotantes();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    static void registrarVoto(Scanner scanner) {
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        // Verificar voto duplicado
        for (Votante v : votantes) {
            if (v.nome.equalsIgnoreCase(nome)) {
                System.out.println("Esse votante já votou!");
                return;
            }
        }

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = lerInt(scanner);

        if (idade < 16) {
            System.out.println("Não pode votar (menor de 16).");
            return;
        }

        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        System.out.println("3 - Abstenção");
        System.out.print("Voto: ");

        int opcaoVoto = lerInt(scanner);
        String voto = "";

        switch (opcaoVoto) {
            case 1:
                voto = "Sim";
                break;
            case 2:
                voto = "Não";
                break;
            case 3:
                voto = "Abstenção";
                break;
            default:
                System.out.println("Voto inválido.");
                return;
        }

        votantes.add(new Votante(nome, cidade, idade, voto));
        System.out.println("Voto registrado com sucesso!");
    }

    static void mostrarResultados() {
        int sim = 0, nao = 0, abstencao = 0;
        int menores = 0, maiores = 0;

        for (Votante v : votantes) {
            switch (v.voto) {
                case "Sim":
                    sim++;
                    break;
                case "Não":
                    nao++;
                    break;
                case "Abstenção":
                    abstencao++;
                    break;
            }

            if (v.idade < 18) {
                menores++;
            } else {
                maiores++;
            }
        }

        int total = votantes.size();

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Sim: " + sim);
        System.out.println("Não: " + nao);
        System.out.println("Abstenção: " + abstencao);
        System.out.println("Total: " + total);

        System.out.println("\nMenores de idade: " + menores);
        System.out.println("Maiores de idade: " + maiores);

        if (total > 0) {
            System.out.printf("%% Sim: %.2f%%\n", (sim * 100.0) / total);
            System.out.printf("%% Não: %.2f%%\n", (nao * 100.0) / total);
        }
    }

    static void listarVotantes() {
        System.out.println("\n=== LISTA DE VOTANTES ===");

        if (votantes.isEmpty()) {
            System.out.println("Nenhum votante registrado.");
            return;
        }

        for (Votante v : votantes) {
            System.out.println("Nome: " + v.nome +
                    " | Cidade: " + v.cidade +
                    " | Idade: " + v.idade +
                    " | Voto: " + v.voto);
        }
    }

    static int lerInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Digite um número válido.");
            scanner.next();
        }
        return scanner.nextInt();
    }
}