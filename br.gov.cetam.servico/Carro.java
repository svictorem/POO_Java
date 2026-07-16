//package br.gov.cetam.modelo;
import br.gov.cetam.servico.ControlavelAmbiental;

public class Carro extends Automovel implements ControlavelAmbiental {
    private int CO_2;
    private String teste;
    private int numeroPortas;
    private String tipoCarroceria;

    public Carro(int ano, String marca, String modelo, double preco, int numeroPortas, String tipoCarroceria) {
        super(ano, marca, modelo, preco);
        this.numeroPortas = numeroPortas;
        this.tipoCarroceria = tipoCarroceria;
    }

    public int getnumeroPortas() {
        return numeroPortas;
    }

    public void setnumeroPortas(int numeroPortas) {
        this.numeroPortas = numeroPortas;
    }

    public String gettipoCarroceria() {
        return tipoCarroceria;
    }

    public void settipoCarroceria(String tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }

    public void abrirPortaMalas() {
        System.out.println("O Porta-malas do carro " + getModelo() + " (" + gettipoCarroceria() + ") foi aberto pelo controle remoto.");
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

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("--- Especificações do Carro ---");
        System.out.println("Número de Portas: " + this.numeroPortas);
        System.out.println("Tipo de Carroceria: " + this.tipoCarroceria);
        System.out.println("Teste Realizado Carro de Passeio: " + this.CO_2);
    System.out.println("Teste Concluido com sucesso! " + this.teste);
        System.out.println("================================");
    }
}