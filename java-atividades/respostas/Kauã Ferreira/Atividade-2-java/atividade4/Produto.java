public class Produto {
    private String nome; private double preco;
    public Produto(String nome, double preco) { this.nome = nome; this.preco = preco; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public double calcularDesconto() { return 0; }
    public void exibirProduto() {
        double d = calcularDesconto();
        System.out.printf("%s | Preço: R$ %.2f | Desconto: R$ %.2f | Final: R$ %.2f%n", nome, preco, d, preco - d);
    }
}
