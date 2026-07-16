//package br.gov.cetam.modelo;

// Superclasse Automovel - Classe pai
public abstract class Automovel {
    private String modelo;
    private String marca;
    private int ano;
    private double preco;
    private boolean motorLigado = false;

    public Automovel(int ano, String marca, String modelo, double preco) {
        this.ano = ano;
        this.marca = marca;
        this.modelo = modelo;
        this.preco = preco;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isMotorLigado() {
        return motorLigado;
    }

    public void setMotorLigado(boolean motorLigado) {
        this.motorLigado = motorLigado;
    }

    public void ligarMotor() {
        if (!motorLigado) {
            motorLigado = true;
            System.out.println("Motor ligado.");
        } else {
            System.out.println("O motor ja esta ligado.");
        }
    }

    public void desligarMotor() {
        if (motorLigado) {
            motorLigado = false;
            System.out.println("Motor desligado.");
        } else {
            System.out.println("O motor ja esta desligado.");
        }
    }

    public void novoPreco(double novoPreco) {
        this.preco = novoPreco;
        System.out.println("Novo preco definido: R$" + novoPreco);
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Preco: R$" + preco);
        System.out.println("Motor ligado: " + (motorLigado ? "Sim" : "Nao"));
    }
}