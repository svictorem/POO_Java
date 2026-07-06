public class Carro extends Automovel {
    private String cor;

    public Carro(int ano, String marca, String modelo, double preco, String cor) {
        super(ano, marca, modelo, preco);
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Ano: " + getAno());
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Preco: " + getPreco());
        System.out.println("Cor: " + getCor());
        System.out.println("Motor ligado: " + isMotorLigado());
    }
    
}
