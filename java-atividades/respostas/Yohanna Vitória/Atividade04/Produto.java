public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0;
    }

    public void exibirProduto() {
        System.out.println("Nome: " + nome);
        System.out.printf("Preço original: R$ %.2f%n", preco);
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
}
