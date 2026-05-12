public class Numeros {
    public static void main(String[] args) {
        System.out.println("\nNumeors Pares:");
        System.out.print("| ");
        int Soma = 0;
        for (int i = 1; i <= 10; i++) {
            Soma +=i;
            if (i % 2 == 0)
                System.out.print(i + " | ");
        }

        System.out.println("\n\nNumeors Impares:");
        System.out.print("| ");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0)
                System.out.print(i + " | ");
        }

        System.out.print("\n\nSoma total:\n| " + Soma + " |");

    }

}
