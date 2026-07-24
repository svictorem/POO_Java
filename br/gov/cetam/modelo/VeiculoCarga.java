package br.gov.cetam.modelo;

public abstract class VeiculoCarga extends VeiculoTerrestre {
    private double capacidadeCargaToneladas;

    public VeiculoCarga(String placa, String marca, String modelo, int ano, double valorComercial, double capacidadeCargaToneladas) {
        super(placa, marca, modelo, ano, valorComercial);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
    }

    // Método getter público que retorna a capacidade de carga em toneladas
    public double getCapacidadeCargaToneladas() {
        return capacidadeCargaToneladas;
    }

    // Método setter público para definir a capacidade de carga
    public void setCapacidadeCargaToneladas(double capacidadeCargaToneladas) {
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
    }
}
