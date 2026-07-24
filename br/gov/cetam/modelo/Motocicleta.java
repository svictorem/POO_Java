package br.gov.cetam.modelo;

public class Motocicleta extends VeiculoTerrestre {
    private int cilindrada;
    private String tipoPartida;
    
    public Motocicleta (String placa, String marca, String modelo, int ano, double valorComercial, int cilindrada, String tipoPartida){
        super(placa, marca, modelo, ano, valorComercial);
        this.cilindrada = cilindrada;
        this.tipoPartida = tipoPartida;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getTipoPartida() {
        return tipoPartida;
    }

    public void setTipoPartida(String tipoPartida) {
        this.tipoPartida = tipoPartida;
    }

    // Sobrescreve o método de vistoria ambiental adaptado para motocicletas
    @Override
    public void realizarVistoriaGases() {
        // Exibe mensagem de teste de ruído e emissão com base na cilindrada da moto
        System.out.println("[Vistoria] Teste de ruído e gases para motocicleta de " + cilindrada + " cilindradas...");
        // Exibe resultado atestando a conformidade do escapamento
        System.out.println("Escape esportivo/original em conformidade com as normas.");
    }

    // Sobrescreve o método da interface para emitir o laudo ambiental
    @Override
    public boolean emitirLaudoSeguranca() {
        // Retorna true indicando aprovação da moto
        return true;
    }

    // Sobrescreve o método para exibir os dados técnicos da motocicleta
    @Override
    public void exibirFichaTecnica() {
        // Exibe cabeçalho da ficha técnica
        System.out.println("\n--- Ficha Técnica: Motocicleta ---");
        // Exibe placa, modelo e cilindradas da moto
        System.out.println("Placa: " + getPlaca() + " | Modelo: " + getModelo() + " (" + cilindrada + "cc)");
        // Exibe o tipo de partida e valor comercial da moto
        System.out.println("Partida: " + tipoPartida + " | Valor: R$" + getValorComercial());
    }
}
