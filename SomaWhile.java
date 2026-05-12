import java.util.Scanner;

public class SomaWhile {

    public static void main(String[] args) {

        // Parte 1: soma de 1 a 100
        int soma = 0;
        int i = 1;

        while (i <= 100) {
            soma += i;
            i++;
        }

        System.out.println("Soma de 1 a 100: " + soma);

        // Parte 2: ler números até digitar 0
        Scanner scanner = new Scanner(System.in);
        int numero;
        int somaUsuario = 0;

        System.out.println("\nDigite números para somar (0 para parar):");

        numero = scanner.nextInt();

        while (numero != 0) {
            somaUsuario += numero;
            numero = scanner.nextInt();
        }

        System.out.println("Soma dos números digitados: " + somaUsuario);

        scanner.close();
    }
}