package br.gov.cetam.modelo;

public class Carro extends VeiculoTerrestre {
    private String porte;
    private int numeroPortas;
    private String tipoCarroceria;

    public Carro(String placa, String marca, String modelo, int ano, double valorComercial, int numeroPortas, String porte, String tipoCarroceria) {
        super(placa, marca, modelo, ano, valorComercial);
        this.numeroPortas = numeroPortas;
        this.porte = porte;
        this.tipoCarroceria = tipoCarroceria;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public int getNumeroPortas() {
        return numeroPortas;
    }

    public void setNumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    public String getTipoCarroceria() {
        return tipoCarroceria;
    }

    public void setTipoCarroceria(String tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }

    public void abrirPortaMalas() {
        System.out.println("O Porta-malas do carro " + getModelo() + " (" + getTipoCarroceria() + ") foi aberto pelo controle remoto.");
    }

    @Override
    public void realizarVistoriaGases(){
        System.out.println("Realizar teste de emissoes de CO2 para o carro de passei (" + getModelo() + ")...");
        System.out.println("Teste Concluido! Baixa emissao de gases poluentes.");
    }

    @Override
    public boolean emitirLaudoSeguranca(){
        System.out.println("Laudo tecnico emitido para carro de passeio. ");
        return true;
    }

    // Sobrescreve o método abstrato para exibir os dados técnicos do carro
    @Override
    public void exibirFichaTecnica() {
        // Exibe o cabeçalho da ficha técnica do carro
        System.out.println("\n--- Ficha Técnica: Carro de Passeio ---");
        // Exibe a placa e o modelo obtidos via getters herdados, além do porte do veículo
        System.out.println("Placa: " + getPlaca() + " | Modelo: " + getModelo() + " | Porte: " + porte);
        // Exibe a quantidade de portas, tipo de carroceria e o valor comercial
        System.out.println("Portas: " + numeroPortas + " | Carroceria: " + tipoCarroceria + " | Preço: R$" + getValorComercial());
    }
}