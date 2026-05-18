import java.util.Scanner;

import javax.lang.model.util.ElementScanner14;

public class Resort {
    public static void main(String[] args) {

        int Categoria = 0;
        double ValorDiaria = 0;
        String Classificacao = "";
        double ValorTotal;

        Scanner entrada = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {

            System.out.print("Digite sua idade: ");
            int idade = entrada.nextInt();

            System.out.print("Digite as diarias: ");
            int diarias = entrada.nextInt();

            if (idade >= 0 && idade <= 10) {
                Categoria = 1;
                ValorDiaria = 500.12;
            } else if (idade >= 11 && idade <= 59) {
                Categoria = 2;
                ValorDiaria = 1000.14;
            } else if (idade >= 60) {
                Categoria = 3;
                ValorDiaria = 700.25;
            } else {
                Categoria = 0;
                ValorDiaria = 0;
            }

            switch (Categoria) {
                case 0:
                    Classificacao = "Desconhecido";
                    break;
                case 1:
                    Classificacao = "Criança";
                    break;
                case 2:
                    Classificacao = "Adulto";
                    break;
                case 3:
                    Classificacao = "Idoso";
                    break;
            }

            ValorTotal = (ValorDiaria * diarias);

            System.out.println(" Idade: " + idade + " | Categoria: " + Categoria + " | Valor Diarias:" + ValorTotal);

            if (ValorTotal > 3000) {
                System.out.print("Cliente Fiel");
            } else {
                System.out.print("Evoluir na Fidelidade");
            }
            System.out.println("\n\n");
        }
    }
}