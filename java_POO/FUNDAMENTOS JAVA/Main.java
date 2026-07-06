public class Main{
    public static void main(String[] args) {
        Automovel carro1 = new Automovel(2020, "Toyota", "Corolla", 80000.0);
        Automovel carro2 = new Automovel(2021, "Honda", "Civic", 90000.0);

        System.out.println("\nInformacoes dos carros:");
        carro1.exibirInformacoes();
        System.out.println("\n");
        carro2.exibirInformacoes();

        System.out.println("\nTestando interacoes com o Toyota:");
        carro1.ligarMotor();
        carro1.desligarMotor();
        carro1.novoPreco(85000.0);
        

        System.out.println("\nTestando interacoes com o Honda:");
        carro2.ligarMotor();
        carro2.novoPreco(95000.0);
        

        System.out.println("\nInformacoes atualizadas dos carros:");
        carro1.exibirInformacoes();
        System.out.println("\n");
        carro2.exibirInformacoes();
    }
} 