package br.gov.cetam.modelo.app;

import br.gov.cetam.modelo.Carro;
import br.gov.cetam.modelo.Caminhao;

public class MainHeranca {
    public static void main(String[] args) {
        System.out.println("Sistema Integrado da Concessionaria\n");

        // 1. Instanciando um Caminhão (Subclasse 1)
        Caminhao caminhao1 = new Caminhao(80.0, 6, 2024, "Scania", "R 540", 720000.00); 
        // 2. Instanciando diferentes carros (Subclasse 2)
        // Aqui demonstramos os exemplos de carroceria: SUV, Sedan, Hatch, e Cupê
        Carro carro1 = new Carro (2025, "Honda", "HR-V", 160000.0, 4, "SUV");
        Carro carro2 = new Carro (2024, "Toyota", "Corola", 150000.0, 4, "Sedan");
        Carro carro3 = new Carro(2022, "Chevrolet", "Onix", 85000.0, 4, "Hatch");
        Carro carro4 = new Carro(2026, "Ford", "Mustang", 250000.0, 2, "Cupê");

        // 3. Testando interações com os Carros de Passeio (Métodos herdados e exclusivos)
        System.out.println("=== VISTORIA AMBIENTAL: VEICULOS DE PASSEIO ===");
        carro1.realizarVistoriaGases();
        System.out.println("Laudo Aprovado? " + carro1.emitirLaudoSeguranca());

        System.out.println("=== VISTORIA AMBIENTAL: VEICULOS DE PASSEIO ===");
        carro2.realizarVistoriaGases();
        System.out.println("Laudo Aprovado? " + carro2.emitirLaudoSeguranca());

        System.out.println("=== VISTORIA AMBIENTAL: VEICULOS DE PASSEIO ===");
        carro3.realizarVistoriaGases();
        System.out.println("Laudo Aprovado? " + carro3.emitirLaudoSeguranca());

        System.out.println("=== VISTORIA AMBIENTAL: VEICULOS DE PASSEIO ===");
        carro4.realizarVistoriaGases();
        System.out.println("Laudo Aprovado? " + carro4.emitirLaudoSeguranca());

        //Simulação de teste para o Caminhão
        System.out.println("=== VISTORIA AMBIENTAL: VEICULOS PESADO ===");
        caminhao1.realizarVistoriaGases();
        System.out.println("Laudo Aprovado? " + caminhao1.emitirLaudoSeguranca());

        System.out.println();
        carro3.ligarMotor();
        carro3.novoPreco(87000.0);

        System.out.println();
        carro4.abrirPortaMalas();

         // 4. Testando o Caminhão para contrapor com as regras do Carro
        System.out.println("\n=== Interagindo com o Caminhão ===");
        caminhao1.ligarMotor();
        caminhao1.carregarCarga(45.0); // Método exclusivo de Caminhao

        // 5. Exibindo as Fichas Técnicas Personalizadas (Polimorfismo em Ação)
        System.out.println("\n=== FICHAS TÉCNICAS DOS CARROS DE PASSEIO ===");
        carro1.exibirInformacoes();
        carro2.exibirInformacoes();
        carro3.exibirInformacoes();
        carro4.exibirInformacoes();

        System.out.println("=== FICHA TÉCNICA DO TRANSPORTE PESADO ===");
        caminhao1.exibirInformacoes();
    }
}