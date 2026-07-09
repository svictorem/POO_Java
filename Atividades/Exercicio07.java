public class Exercicio07 {
    public static void main(String[] args){
        int anterior = 0;
        int atual = 1;

        System.out.println(anterior + " ");

        while (atual <= 100) { 
            System.out.println(atual + " ");
            int proximo =  anterior + atual;
            anterior = atual;
            atual = proximo;
        }
        // Imprimir o próximo que passou de 100.
        System.out.print(atual);
        System.out.println();
    }
}
