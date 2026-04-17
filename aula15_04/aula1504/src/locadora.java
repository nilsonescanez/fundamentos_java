import java.util.Scanner;

public class locadora {
    public static void main(String[] args) {
        
        int idade;
        String cnhValida;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual a sua idade?");
        idade = teclado.nextInt();

        teclado.nextLine();

        System.out.println("Você possui CNH valida? (sim/nao");
        cnhValida = teclado.nextLine();

        if (idade >=21 && cnhValida.equals("sim")){
            System.out.println("Você pode alugar um carro!");
        } else {
            System.out.println("Você NÃO pode alugar um carro!");
        }
    }
}
