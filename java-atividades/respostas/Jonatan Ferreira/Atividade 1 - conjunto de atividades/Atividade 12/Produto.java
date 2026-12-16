public class Produto {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = this.quantidade + quantidade;
            System.out.println("Estoque atualizado com sucesso!");
        } else {
            System.out.println("Quantidade inválida!");
        }
    }

    void retirarEstoque(int quantidade) {
        if (quantidade > 0 && this.quantidade >= quantidade) {
            this.quantidade = this.quantidade - quantidade;
            System.out.println("Retirada realizada com sucesso!");
        } else {
            System.out.println("Estoque insuficiente ou quantidade inválida!");
        }
    }

    void mostrarEstoque() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("--------------------");
    }
}