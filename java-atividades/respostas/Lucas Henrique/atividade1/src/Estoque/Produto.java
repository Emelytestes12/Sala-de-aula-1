package Estoque;

class Produto {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Invalidado. A quantidade deve ser maior que zero.");
        } else {
            this.quantidade += quantidade;
            System.out.println(quantidade + " unidades adicionadas ao estoque de " + this.nome);
        }
    }

    void retirarEstoque(int quantidade) {
        if (quantidade > this.quantidade) {
            System.out.println("Invalidado. A quantidade solicitada excede o estoque de " + this.nome);
        } else {
            this.quantidade -= quantidade;
            System.out.println(quantidade + " unidades retiradas do estoque de " + this.nome);
        }
    }

    void mostrarEstoque() {
        System.out.println("Produto: " + this.nome);
        System.out.println("Preco: R$" + this.preco);
        System.out.println("Quantidade em estoque: " + this.quantidade);
    }
}
