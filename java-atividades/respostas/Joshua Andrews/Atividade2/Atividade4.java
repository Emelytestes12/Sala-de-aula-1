public class Atividade4 {

    public static void main(String[] args) {

        ProdutoEletronico produto1 = new ProdutoEletronico("Notebook", 3500, 12);
        ProdutoEletronico produto2 = new ProdutoEletronico("Celular", 2000, 24);

        ProdutoAlimenticio produto3 = new ProdutoAlimenticio("Arroz", 30, "30/12/2026");
        ProdutoAlimenticio produto4 = new ProdutoAlimenticio("Feijao", 10, "15/12/2026");

        produto1.exibirProduto();

        System.out.println();

        produto2.exibirProduto();

        System.out.println();

        produto3.exibirProduto();

        System.out.println();

        produto4.exibirProduto();

    }
}

class Produto {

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
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;

        System.out.println("Nome: " + nome);
        System.out.println("Preco original: R$ " + preco);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Preco final: R$ " + precoFinal);
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

class ProdutoEletronico extends Produto {

    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }

    @Override
    public void exibirProduto() {
        System.out.println("=== PRODUTO ELETRONICO ===");
        super.exibirProduto();
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}

class ProdutoAlimenticio extends Produto {

    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirProduto() {
        System.out.println("=== PRODUTO ALIMENTICIO ===");
        super.exibirProduto();
        System.out.println("Data de validade: " + dataValidade);
    }
}

