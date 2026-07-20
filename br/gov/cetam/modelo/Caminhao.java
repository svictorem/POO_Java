package br.gov.cetam.modelo;

import br.gov.cetam.servico.ControlavelAmbiental;

public class Caminhao extends Automovel implements ControlavelAmbiental {
    private double capacidadeCarga;
    private int numeroEixos;

    public Caminhao(double capacidadeCarga, int numeroEixos, int ano, String marca, String modelo, double preco) {
        super(ano, marca, modelo, preco);
        this.capacidadeCarga = capacidadeCarga;
        this.numeroEixos = numeroEixos;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public void setCapacidadeCarga(double capacidadeCarga) {
        this.capacidadeCarga = capacidadeCarga;
    }

    public int getNumeroEixos() {
        return numeroEixos;
    }

    public void setNumeroEixos(int numeroEixos) {
        this.numeroEixos = numeroEixos;
    }

    // Método exclusivo da subclasse
    public void carregarCarga(double peso) {
        if (peso <= this.capacidadeCarga) {
            System.out.println("O caminhão " + getModelo() + " foi carregado com " + peso + " toneladas.");
        } else {
            System.out.println("Alerta de Segurança: Peso de " + peso + "t excede o limite máximo de " + this.capacidadeCarga + "t!");
        }
    }

    //Sobrescrita de Método (Polimorfismo): Vamos adaptar a Ficha Técnica para o caminhão.
    @Override
    public void realizarVistoriaGases(){
        System.out.println("Iniciando teste de capacidade de fumaça preta no escapamento do caminhao (" + getModelo() + ")");
        System.out.println("Nivel de particulas dentro do limite permitido pela legalizacao da carga pesada. ");
    }

    @Override
    public boolean emitirLaudoSeguranca(){
        System.out.println("Laudo de Segurança Ambiental de Tranporte pesado valido. ");
        return true;
    }

    // Sobrescrita de Método (Polimorfismo): Vamos adaptar a Ficha Técnica para o Caminhão
    @Override // Esta anotação avisa o compilador que estamos modificando um método que veio da classe mãe
    public void exibirInformacoes() {
        // Podemos chamar o comportamento do método original usando super.exibirFichaTecnica()
        super.exibirInformacoes();
        // E agora adicionamos as informações específicas do caminhão no final
        System.out.println("--- Dados do Transporte Pesado ---");
        System.out.println("Capacidade Máxima: " + this.capacidadeCarga + " Toneladas");
        System.out.println("Número de Eixos: " + this.numeroEixos);
        System.out.println("==================================\n");
    }
}
