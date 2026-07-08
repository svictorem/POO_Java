public class Exercicio04 {
    public static void main(String[] args) {
        // int linhas = 4;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((i * j) + " "); // Imprima a tabuada de 1 a 4
            }
            System.out.println(" ");
        }
    }
}