import java.util.Random;

public class lanzardado {
    public static void main(String[] args) {

        Random random = new Random();
        int tiro = 0;
        

        for (int i = 1; i <= 10; i++) {
            int numero = random.nextInt(6) + 1;
         System.out.println("tiros " +i+": "   + numero);
            if (numero % 2 ==0) {
                tiro++;}
        }
//System.out.println("Número de tiro:  " + tiro);
    }
}
