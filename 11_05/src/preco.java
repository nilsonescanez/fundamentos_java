import java.util.Arrays;
import java.util.Scanner;


  public class preco
   {
    public static void main(String[] args) {
        
        Double[] precos = {19.90, 5.50, 12.75, 45.00, 8.99};

        Arrays.sort(precos);
        System.out.println("Preços ordenados");

        for (Double preco : precos){
            System.out.println(preco);
        }

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o preço que deseja");
        double valorProcurado = scanner.nextDouble();

        int posicao = Arrays.binarySearch(precos, valorProcurado);
        if (posicao >= 0) {
        System.out.println("Preço encontrato");
        System.out.println("Posição após ordenação:" + posicao);
        } else {
        System.out.println("Preço não encontrado na lista");}

        scanner.close();
    }
    
}
