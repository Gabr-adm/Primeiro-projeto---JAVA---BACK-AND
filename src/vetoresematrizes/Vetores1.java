package vetoresematrizes;

public class Vetores1 {

    private String nome;
    private double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Vetores1(String nome, double preco){
        this.nome = nome;
        this.preco = preco;

    }
}
