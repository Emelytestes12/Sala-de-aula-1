public class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10; // 10% de desconto
    }

    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Garantia: " + garantiaMeses + " meses");
        System.out.printf("Desconto: R$ %.2f (10%%)%n", calcularDesconto());
        System.out.printf("Preço final: R$ %.2f%n", getPreco() - calcularDesconto());
        System.out.println("-----------------------");
    }
}
