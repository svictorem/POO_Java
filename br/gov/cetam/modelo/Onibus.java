package br.gov.cetam.modelo;

public class Onibus extends VeiculoTerrestre {
    private int capacidadePassageiros;
    private boolean articulado;
    
    public Onibus(String placa, String marca, String modelo, int ano, double valorComercial, int capacidadePassageiros, boolean articulado) {
        super(placa, marca, modelo, ano, valorComercial);
        this.capacidadePassageiros = capacidadePassageiros;
        this.articulado = articulado;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void setCapacidadePassageiros(int capacidadePassageiros) {
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public boolean isArticulado() {
        return articulado;
    }

    public void setArticulado(boolean articulado) {
        this.articulado = articulado;
    }

    // Sobrescreve o método de vistoria de gases para transporte coletivo
    @Override
    public void realizarVistoriaGases(){
        System.out.println("[Vistoria coletiva] Teste de capacidade para Onibus Diesel de alta capacidade ");
        System.out.println("Filtros de particulas catalisadores validados ");
    }

    // Sobrescreve o método da interface para emitir o laudo de segurança
    @Override
    public boolean emitirLaudoSeguranca(){
        return true;
    }

    // Sobrescreve o método abstrato para exibir a ficha técnica do ônibus
    @Override
    public void exibirFichaTecnica() {
        // Exibe o título da ficha técnica
        System.out.println("\n--- Ficha Técnica: Ônibus de Passageiros ---");
        // Exibe a placa e a capacidade máxima de passageiros
        System.out.println("Placa: " + getPlaca() + " | Capacidade: " + capacidadePassageiros + " passageiros");
        // Exibe se é articulado usando operador ternário (Sim se true, Não se false) e o valor comercial
        System.out.println("Articulado: " + (articulado ? "Sim" : "Não") + " | Valor: R$" + getValorComercial());
    }
}