public class Produtos {

    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = this.quantidade + quantidade;
            System.out.println("Adicionadas " + quantidade + " unidade(s) de " + nome + ".");
        } else {
            System.out.println("Quantidade inválida.");
        }
    }

    void retirarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
        } else if (quantidade > this.quantidade) {
            System.out.println("Estoque insuficiente de " + nome
                    + ". Disponível: " + this.quantidade + ", pedido: " + quantidade + ".");
        } else {
            this.quantidade = this.quantidade - quantidade;
            System.out.println("Retiradas " + quantidade + " unidade(s) de " + nome + ".");
        }
    }

    void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
    }

    public static void main(String[] args) {
        Produtos p1 = new Produtos();
        p1.nome = "Bolsa ";
        p1.preco = 150.0;
        p1.quantidade = 20;

        Produtos p2 = new Produtos();
        p2.nome = "Cinto";
        p2.preco = 55.0;
        p2.quantidade = 50;

        p1.mostrarEstoque();
        p2.mostrarEstoque();

        p1.adicionarEstoque(20);
        p1.retirarEstoque(5);
        p1.retirarEstoque(100); 

        p2.retirarEstoque(50);
        p2.retirarEstoque(1);   

        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}