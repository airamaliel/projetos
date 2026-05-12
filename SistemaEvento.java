import java.util.ArrayList;
import java.util.Scanner;

class Participante {
    String nome;
    int idade;
    String email;

    Participante(String nome, int idade, String email) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }
}

public class SistemaEvento {

    static ArrayList<Participante> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao = 0;

        while (opcao != 6) {

            System.out.println("\n==== MENU ====");
            System.out.println("1 - Cadastrar participante");
            System.out.println("2 - Listar participantes");
            System.out.println("3 - Buscar participante");
            System.out.println("4 - Remover participante");
            System.out.println("5 - Estatisticas");
            System.out.println("6 - Sair");
            System.out.print("Opcao: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    remover();
                    break;
                case 5:
                    estatisticas();
                    break;
                case 6:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida");
            }
        }
    }

    public static void cadastrar() {

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        // evitar duplicado (diferencial simples)
        for (Participante p : lista) {
            if (p.nome.equalsIgnoreCase(nome)) {
                System.out.println("Ja existe esse nome cadastrado");
                return;
            }
        }

        System.out.print("Idade: ");
        int idade = sc.nextInt();
        sc.nextLine();

        if (idade < 0) {
            System.out.println("Idade invalida");
            return;
        }

        System.out.print("Email: ");
        String email = sc.nextLine();

        if (!email.contains("@")) {
            System.out.println("Email invalido");
            return;
        }

        lista.add(new Participante(nome, idade, email));
        System.out.println("Cadastrado com sucesso");
    }

    public static void listar() {

        if (lista.size() == 0) {
            System.out.println("Nenhum cadastrado");
            return;
        }

        for (int i = 0; i < lista.size(); i++) {
            Participante p = lista.get(i);

            System.out.println("\nNome: " + p.nome);
            System.out.println("Idade: " + p.idade);
            System.out.println("Email: " + p.email);
        }
    }

    public static void buscar() {

        System.out.print("Digite o nome: ");
        String nome = sc.nextLine();

        boolean achou = false;

        for (Participante p : lista) {
            if (p.nome.equalsIgnoreCase(nome)) {
                System.out.println("Encontrado!");
                System.out.println(p.nome + " - " + p.idade + " - " + p.email);
                achou = true;
            }
        }

        if (!achou) {
            System.out.println("Nao encontrado");
        }
    }

    public static void remover() {

        System.out.print("Nome para remover: ");
        String nome = sc.nextLine();

        boolean removido = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).nome.equalsIgnoreCase(nome)) {
                lista.remove(i);
                removido = true;
                break;
            }
        }

        if (removido) {
            System.out.println("Removido com sucesso");
        } else {
            System.out.println("Nao encontrado");
        }
    }

    public static void estatisticas() {

        if (lista.size() == 0) {
            System.out.println("Sem participantes");
            return;
        }

        int total = lista.size();
        int soma = 0;

        int jovens = 0;
        int adultos = 0;
        int idosos = 0;

        for (Participante p : lista) {

            soma += p.idade;

            if (p.idade <= 17) {
                jovens++;
            } else if (p.idade <= 59) {
                adultos++;
            } else {
                idosos++;
            }
        }

        double media = (double) soma / total;

        System.out.println("\nTotal: " + total);
        System.out.println("Media idade: " + media);
        System.out.println("Jovens: " + jovens);
        System.out.println("Adultos: " + adultos);
        System.out.println("Idosos: " + idosos);
    }
}