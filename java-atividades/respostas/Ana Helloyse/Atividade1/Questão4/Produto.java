package Atividade1.Questão4;

public class Produto {

    String nome;
    double preco;
    int quantidade;

public Produto(String nome, double preco, int quantidade) {
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;
}

public double calcularValorEstoque() {
    return preco * quantidade;

}

public void aplicarDesconto(double percentual) {
    preco -= preco * (percentual / 100);
}

public void exibirProduto() {
    System.out.println("Nome do Produto: " + nome);
    System.out.println("Preço: R$ " + preco);
    System.out.println("Quantidade em Estoque: " + quantidade);
    System.out.println("Valor Total em Estoque: R$ " + calcularValorEstoque());
    System.out.println("--------------------"); 
}



}
