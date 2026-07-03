import java.util.Random;

public class matrizaleatoria {
    public static void main(String[] args) {
   Random random = new Random();
    
        for (int i =1 ; i <= 5; i++) {
            for (int j = 1; j <=5; j++) {
                int numero = random.nextInt(5)+1;

                    System.out.print(numero+" ");
                 
                        
            }
            System.out.println();

        }
}
}

