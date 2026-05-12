public class Velocidade {
    public static void main(String[] args) {

       int v1 = 85;
       int v2 = 110;
       int v3 = 115;

       double media = (v1 + v2 + v3) /3.0;

       System.out.print("Velocidade media; " + media);

       if (media > 100) {
        System.out.println("velocidade acima da permitida");
       } else {
        System.out.println("velocidade esta no limite");
       }
    }
    
}
