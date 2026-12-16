package Atividade1.Questão12;

public class ProdutoEstoque {

    String nome;
    double preco;
    int quantidade;

    public ProdutoEstoque(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int quantidade) {
        this.quantidade += quantidade;
        System.out.println("Estoque adicionado. Nova quantidade: " + this.quantidade);
    }

     public void retirarEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            System.out.println("Retirada realizada com sucesso!");
        } else {
            System.out.println("Quantidade insuficiente em estoque!");
        }
    }

    public void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$" + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
    }
    
}
