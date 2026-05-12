import java.util.Scanner;

public class Array10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[10];
        int[] pares = new int[10];
        int[] impares = new int[10];

        int contPar = 0;
        int contImpar = 0;

        int somaPares = 0;
        int somaImpares = 0;
        int somaTotal = 0;

        // Ler os números
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite um número: ");
            numeros[i] = scanner.nextInt();
        }

        // Separar e somar
        for (int i = 0; i < numeros.length; i++) {

            somaTotal += numeros[i];

            if (numeros[i] % 2 == 0) {
                pares[contPar] = numeros[i];
                contPar++;
                somaPares += numeros[i];
            } else {
                impares[contImpar] = numeros[i];
                contImpar++;
                somaImpares += numeros[i];
            }
        }

        // Exibição formatada
        System.out.println("\n================ RESULTADO ================");

        System.out.print("Pares   | ");
        for (int i = 0; i < contPar; i++) {
            System.out.print(pares[i] + " | ");
        }

        System.out.println("\n------------------------------------------");

        System.out.print("Ímpares | ");
        for (int i = 0; i < contImpar; i++) {
            System.out.print(impares[i] + " | ");
        }

        System.out.println("\n------------------------------------------");

        System.out.println("Soma Pares   | " + somaPares + " |");
        System.out.println("Soma Ímpares | " + somaImpares + " |");
        System.out.println("\nSoma Total   | " + somaTotal + " |");

        System.out.println("==========================================");

        scanner.close();
    }
}