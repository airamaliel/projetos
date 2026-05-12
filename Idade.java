import java.util.Scanner;

public class Idade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite sua idade; ");
        int idade = scanner.nextInt();

        if (idade < 0) {
            System.out.println("Idade invalida");
        }
        else if (idade < 12) {
            System.out.println("Criança");
        }
        else if (idade <= 17) {
            System.out.println("Adolescente"); 
        }
        else if (idade <= 59) {
            System.out.println("adulto");
        }
        else {
            System.out.println("Idoso");
        }

        scanner.close();
    }
    
}
