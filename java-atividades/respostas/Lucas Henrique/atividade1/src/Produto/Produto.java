package Produto;

class Produto {
    int codigo;
    String nome;
    double preco;
    int quantidade;

    void exibirInformacoes() {
        System.out.println(nome);
        System.out.println(preco);
        System.out.println(quantidade);
    }

    void calcularValorEstoque() {
        double total = this.preco * this.quantidade;
        System.out.println("O valor total do estoque: R$" + total);
    }
}

