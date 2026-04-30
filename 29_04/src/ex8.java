public class ex8 {
    public static void main(String[] args) {

        imprimirRepetido("Java", 7);
        imprimirRepetido("Estudando", 4);
        imprimirRepetido("Escola", 3);
    }

    public static void imprimirRepetido(String palavra, int quantidade) {
        
        for (int i = 1; i <= quantidade; i++){
            System.out.println(palavra);
        }
    }


}
