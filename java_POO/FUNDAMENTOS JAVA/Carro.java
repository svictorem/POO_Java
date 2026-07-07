public class Carro extends Automovel {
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
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("--- Especificações do Carro ---");
        System.out.println("Número de Portas: " + getnumeroPortas());
        System.out.println("Tipo de Carroceria: " + gettipoCarroceria());
        System.out.println("-------------------------------");
    }
}