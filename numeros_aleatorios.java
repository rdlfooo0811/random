import java.util.Random;
public class numeros_aleatorios {
     public static void main(String[] var0) {
        Random random=new Random();
        for(int i= 1; i <= 10; i++) {
         int numero = random.nextInt(100) +1;
         System.out.println("numero" + i + ": " + numero);
        }

   }
}
