package br.gov.cetam.modelo;

public class Motocicleta extends Automovel {
    private int cilindrada;
    private String tipoPartida;
    
    public Motocicleta(String marca, String modelo, int ano, double preco, int cilindrada, String tipoPartida) {
        super(ano, marca, modelo, preco);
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

    
}
