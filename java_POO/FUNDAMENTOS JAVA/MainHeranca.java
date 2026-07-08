public class MainHeranca {
    public static void main(String[] args) {
        System.out.println("Sistema Integrado da Concessionaria\n");

        // 1. Instanciando um Caminhão (Subclasse 1)
        Caminhao caminhaoGrande = new Caminhao(80.0, 6, 2024, "Scania", "R 540", 720000.00); 
        // 2. Instanciando diferentes carros (Subclasse 2)
        // Aqui demonstramos os exemplos de carroceria: SUV, Sedan, Hatch, e Cupê
        Carro carroSUV = new Carro (2025, "Honda", "HR-V", 160000.0, 4, "SUV");
        Carro carroSedan = new Carro (2024, "Toyota", "Corola", 150000.0, 4, "Sedan");
        Carro carroHatch = new Carro(2022, "Chevrolet", "Onix", 85000.0, 4, "Hatch");
        Carro carroCupe = new Carro(2026, "Ford", "Mustang", 250000.0, 2, "Cupê");

        // 3. Testando interações com os Carros de Passeio (Métodos herdados e exclusivos)
        System.out.println("=== Interagindo com os carros ===");

        carroSUV.ligarMotor();
        carroSUV.abrirPortaMalas();

        System.out.println();
        carroHatch.ligarMotor();
        carroHatch.novoPreco(87000.0);

        System.out.println();
        carroCupe.abrirPortaMalas();

         // 4. Testando o Caminhão para contrapor com as regras do Carro
        System.out.println("\n=== Interagindo com o Caminhão ===");
        caminhaoGrande.ligarMotor();
        caminhaoGrande.carregarCarga(45.0); // Método exclusivo de Caminhao

        // 5. Exibindo as Fichas Técnicas Personalizadas (Polimorfismo em Ação)
        System.out.println("\n=== FICHAS TÉCNICAS DOS CARROS DE PASSEIO ===");
        carroSUV.exibirInformacoes();
        carroSedan.exibirInformacoes();
        carroHatch.exibirInformacoes();
        carroCupe.exibirInformacoes();

        System.out.println("=== FICHA TÉCNICA DO TRANSPORTE PESADO ===");
        caminhaoGrande.exibirInformacoes();
    }
}