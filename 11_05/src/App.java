import java.util.Scanner;

    public class App {
        public static void main(String[] args) throws Exception {

            int[] vetor = new int[4];
            Scanner teclado = new Scanner(System.in);

            int soma = 0;

            for (int contador = 0; contador < vetor.length; contador++) {
             System.out.println("Digite um valor ");
             vetor[contador] = teclado.nextInt();
            }

            System.out.println("================================ ");
            System.out.println("Digite 3 - soma dos valores para do array ");

            
            System.out.println("Valor total da soma");

         teclado.close();
        
    }}
 




    
    
