package ControleEstoque;

public class Main {
    public static void main(String[] args) {

        Produto produto1 = new Produto();
        produto1.nome = "Notebook";
        produto1.preco = 3000;
        produto1.quantidade = 10;
        produto1.adicionarEstoque(5);
        produto1.retirarEstoque(3);
        produto1.mostrarEstoque();

        Produto produto2 = new Produto();
        produto2.nome = "Mouse";
        produto2.preco = 50;
        produto2.quantidade = 20;
        produto2.adicionarEstoque(10);
        produto2.retirarEstoque(5);
        produto2.mostrarEstoque();

    }
}
