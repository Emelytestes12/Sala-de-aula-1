public class ProdutoAlimenticio extends Produto {
    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05; // 5% de desconto
    }

    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Data de validade: " + dataValidade);
        System.out.printf("Desconto: R$ %.2f (5%%)%n", calcularDesconto());
        System.out.printf("Preço final: R$ %.2f%n", getPreco() - calcularDesconto());
        System.out.println("-----------------------");
    }
}
