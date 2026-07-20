package br.gov.cetam.modelo;

import br.gov.cetam.servico.ControlavelAmbiental;

public class Onibus extends Automovel implements ControlavelAmbiental {
    private int capacidadePassageiros;
    private boolean articulado;
    
    public Onibus(String marca, String modelo, int ano, double preco, int capacidadePassageiros, boolean articulado) {
        super(ano, marca, modelo, preco);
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

    @Override
    public void realizarVistoriaGases(){
        System.out.println("[Vistoria coletiva] Teste de capacidade para Onibus Diesel de alta capacidade ");
        System.out.println("Filtros de particulas catalisadores validados ");
    }

    @Override
    public boolean emitirLaudoSeguranca(){
        return true;
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("\n ---- Ficha Tecnica: Onibus de Passeio ----");
        System.out.println("Marca: " + getMarca() + " | Capacidade: " + capacidadePassageiros + "passageiros ");
    }
}