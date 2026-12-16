public class Produto {
    String nome;
    double preco;
    int quantidade;
    
    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    double calcularValorEstoque() {
        return preco * quantidade;
    }

    void aplicarDesconto(double percentual) { // desafio
        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * percentual / 100);
            System.out.println("Desconto de " + percentual + "% aplicado em " + nome );
        } else {
            System.out.println("Percentual de desconto inválido");
        }
    }

    void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor em estoque: R$ " + calcularValorEstoque());

    }

    // MAIN
    public static void main(String[] args) {
        Produto p1 = new Produto("Bolo", 20.0, 10);
        Produto p2 = new Produto("Pão", 2.0, 25);
        Produto p3 = new Produto("Frango", 30.0, 5);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();

        // desafio
        p3.aplicarDesconto(5);
        p3.exibirProduto();
    }
}