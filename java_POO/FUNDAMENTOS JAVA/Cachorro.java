public class Cachorro{
    private String raca;
    private  String nome;
    private  int idade;
    private  double peso;

    public Cachorro(int idade, String nome, double peso, String raca) {
        this.idade = idade;
        this.nome = nome;
        this.peso = peso;
        this.raca = raca;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void exibirCachorro(){
        System.out.println("Raca: " + raca);
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
    }
}