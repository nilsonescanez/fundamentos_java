
import java.util.Scanner;

public class JogoAdivinhação {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = 73;
        int palpite = 0;
        int tentativas = 0;

        System.out.println("🎯 Bem-vindo ao Jogo de Adivinhação!");
        System.out.println("Tente adivinhar o número entre 1 e 100.");
        System.out.println(" Voçê ganha um premio");
        while (palpite != numeroSecreto) {
            System.out.print("Digite seu palpite: ");
            palpite = scanner.nextInt();
            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("🔼 Maior!");
            } else if (palpite > numeroSecreto) {
                System.out.println("🔽 Menor!");
            }
        }

        System.out.println("Voçê Ganhou");

        scanner.close();
    }
}