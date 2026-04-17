import java.util.Scanner;

public class Scaner {

    public static void main(String[] args) throws Exception {


        String nome;
        int idade;
        double altura;
        String cidade;

        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Qual o seu nome?");
        nome = teclado.nextLine();
        System.out.println("ola, " + nome);

        System.out.println("Qual a sua idade?");
        idade = teclado.nextInt();
        System.out.println("Você tem " + idade + " anos");

        System.out.println("Qual sua altura?");
        altura = teclado.nextDouble();
        System.out.println("Você tem " + altura + " de altura");

        teclado.nextLine();

        System.out.println("Qual cidade Você mora?");
        cidade = teclado.nextLine();
        System.out.println("Você mora em " + cidade );


    }
}

     

