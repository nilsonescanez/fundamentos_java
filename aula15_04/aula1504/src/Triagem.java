import java.util.Scanner;

public class Triagem {
    
    public static void main(String[] args) {
        
        int idade;
        String gestante;
        String pcd;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual sua idade?");
        idade = teclado.nextInt();

        teclado.nextLine();
        
        System.out.println("Você é gestante? (sim/não)");
        gestante = teclado.nextLine();

        System.out.println("Você é PCD? (sim/não)");
        pcd = teclado.nextLine();

        if (idade >= 65 || gestante.equals("sim") || pcd.equals("sim")){
            System.out.println("Fila prioritaria");
        } else{
            System.out.println( "Fila comum");
        }
    
    }
}
