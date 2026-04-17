import java.util.Scanner;

public class Parouimpar {
    public static void main(String[] args) {
       
    
        int numero;
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Digite um numero inteiro");
        numero = teclado.nextInt();
         
        if (numero % 2 == 0 ) {
            System.out.println("O numero é par!");
        } else {

            System.out.println("O numéro é impar!");
        }
        }

        
}