package br.gov.cetam.modelo;

import br.gov.cetam.servico.ControlavelAmbiental;

public abstract class VeiculoTerrestre implements ControlavelAmbiental {
    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valorComercial;
    private boolean motorLigado;

    // Construtor da classe VeiculoTerrestre para inicializar os atributos principais
    public VeiculoTerrestre(String placa, String marca, String modelo, int ano, double valorComercial) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.valorComercial = valorComercial;
        this.motorLigado = false;
    }

    // Getters e Setters// (Métodos de acesso e modificação dos atributos encapsulados)
    public String getPlaca() { 
        return placa; 
    }

    public void setPlaca(String placa) { 
        this.placa = placa; 
    }

    public String getMarca() { 
        return marca; 
    }

    public void setMarca(String marca) { 
        this.marca = marca; 
    }

    public String getModelo() { 
        return modelo; 
    }

    public void setModelo(String modelo) { 
        this.modelo = modelo; 
    }

    public int getAno() { 
        return ano; 
    }

    public void setAno(int ano) { 
        this.ano = ano; 
    }

    public double getValorComercial() { 
        return valorComercial; 
    }

    public void setValorComercial(double valorComercial) { 
        this.valorComercial = valorComercial; 
    }

    public boolean isMotorLigado() { 
        return motorLigado; 
    }

    public void setMotorLigado(boolean motorLigado) { 
        this.motorLigado = motorLigado; 
    }

    // Método público responsável por ligar o motor do veículo
    public void ligarMotor() {
        // Verifica se o motor NÃO está ligado
        if (!this.motorLigado) {
            // Altera o estado do motor para ligado (true)
            this.motorLigado = true;
            // Exibe mensagem informando que o motor foi acionado
            System.out.println(" [" + this.modelo + "] Motor acionado.");
        } else {
            // Exibe mensagem informando que o motor já se encontrava ligado
            System.out.println(" [" + this.modelo + "] O motor já está funcionando.");
        }
    }

    // Método público responsável por desligar o motor do veículo
    public void desligarMotor() {
        // Verifica se o motor está ligado
        if (this.motorLigado) {
            // Altera o estado do motor para desligado (false)
            this.motorLigado = false;
            // Exibe mensagem informando que o motor foi desligado
            System.out.println(" [" + this.modelo + "] Motor desligado.");
        } else {
            // Exibe mensagem informando que o motor já se encontrava desligado
            System.out.println(" [" + this.modelo + "] O motor já está desligado.");
        }
    }

    // Declaração de método abstrato que obriga todas as subclasses a implementarem a exibição da ficha técnica
    public abstract void exibirFichaTecnica();
}