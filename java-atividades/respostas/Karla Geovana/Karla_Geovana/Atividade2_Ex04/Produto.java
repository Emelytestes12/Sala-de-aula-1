public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public double calcularDesconto() {
        return 0;
    }

    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço original: " + preco);
        System.out.println("Desconto: " + calcularDesconto());
        System.out.println("Preço final: " + (preco - calcularDesconto()));
    }
}
