public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual >= 0 && percentual <= 100) {
            preco -= preco * percentual / 100;
        } else {
            System.out.println("Percentual de desconto invalido.");
        }
    }

    public void exibirProduto() {
        System.out.printf("Produto: %s%nPreco: R$ %.2f%nQuantidade: %d%nValor em estoque: R$ %.2f%n%n",
                nome, preco, quantidade, calcularValorEstoque());
    }
}
