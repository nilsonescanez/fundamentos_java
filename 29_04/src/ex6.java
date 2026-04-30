public class ex6 {
    public static void main(String[] args) {
        aplicaeDesconto("tv", 2000);

        aplicaeDesconto("Geladeira", 1500);
    }

    public static void aplicaeDesconto(String nomeProduto, double precoOriginal) {
        double desconto = precoOriginal * 0.3;
        double precoFinal = precoOriginal - desconto;


        System.out.println("Promoção: ");
        System.out.println("Produto: " + nomeProduto + " caiu de R$" + precoOriginal);
        System.out.println("para R$" + precoFinal); 
        
    }










    
}
