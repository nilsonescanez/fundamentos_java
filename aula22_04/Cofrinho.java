
import java.util.Scanner;

public class Cofrinho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double moeda;
        double total = 0;

        do {
            System.out.print("Digite o valor da moeda: ");
            moeda = scanner.nextDouble();
            total += moeda;
        } while (moeda != 0);

        System.out.println("Você guardou um total de R$ " + total);

        scanner.close();
    }
}