import java.util.Random;

public class pares_impares {
    public static void main(String[] args) {

        Random random = new Random();
        int pares = 0;
        int impares = 0;

        for (int i = 1; i <= 20; i++) {
            int numero = random.nextInt(50) + 1;
         System.out.println("Número:  " + numero);
            if (numero % 2 ==0) {
                pares++;}
            else{impares++;}
        }
         System.out.println("Número pares:  " + pares);
         System.out.println("Número impares:  " + impares);
    }
}
