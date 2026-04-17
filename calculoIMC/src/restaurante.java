import java.util.Scanner;

public class restaurante {
    public static void main(String[] args) throws Exception {


        double valorConta;
        int numeroPessoas;
        int taxaServiço;
        double valorFinal;
        double valorUnitario;
        
        

        Scanner teclado = new Scanner(System.in);

        System.out.println("Qual o valor da conta?");
        valorConta = teclado.nextDouble();

        System.out.println("Qual o numero de pessoas?");
        numeroPessoas = teclado.nextInt();

        System.out.println("Qual a porcetagem da taxa de serviço?");
        taxaServiço = teclado.nextInt();

        valorFinal = (taxaServiço * 100 / valorConta) + valorConta;
        valorUnitario = valorFinal / numeroPessoas;

        System.out.println("O valor final por pessoa é de Rs" + valorUnitario);


    }


        

}
 