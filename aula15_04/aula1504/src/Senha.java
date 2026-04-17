import java.util.Scanner;

public class Senha {
    public static void main(String[] args) {
        
        String senhaDigitada;
        String senhaCorreta = "admin123";

        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a senha correta: ");
        senhaDigitada = teclado.nextLine();

        if (senhaDigitada.equals(senhaCorreta)){
        System.out.println("Login aprovado!");
        } else{
            System.out.println("Senha incorreta! Acesso negado!");
        }
        
        
        }
}
