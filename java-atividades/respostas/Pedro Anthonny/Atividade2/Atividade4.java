//Atividade 4 — Sistema de Produtos

class Produto {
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
        double desconto = calcularDesconto();
        System.out.println("Produto: " + nome);
        System.out.printf("Preço original: R$ %.2f%n", preco);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Preço final: R$ %.2f%n", preco - desconto);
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
        return getPreco() * 0.10; // 10%
    }

    @Override
    public void exibirProduto() {
        System.out.println("Tipo: Eletrônico");
        super.exibirProduto();
        System.out.println("Garantia: " + garantiaMeses + " meses");
        System.out.println("-----------------------");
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
        return getPreco() * 0.05; // 5%
    }

    @Override
    public void exibirProduto() {
        System.out.println("Tipo: Alimentício");
        super.exibirProduto();
        System.out.println("Validade: " + dataValidade);
        System.out.println("-----------------------");
    }
}

public class Atividade4 {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone de ouvido", 200.00, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz 5kg", 25.00, "20/03/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite 1L", 6.50, "15/01/2027");

        eletronico1.exibirProduto();
        eletronico2.exibirProduto();
        alimento1.exibirProduto();
        alimento2.exibirProduto();
    }
}