package Estoque;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Teclado";
        produto1.preco = 150.00;
        produto1.quantidade = 20;
        produto1.adicionarEstoque(10);
        produto1.retirarEstoque(5);
        produto1.mostrarEstoque();

        Produto produto2 = new Produto();
        produto2.nome = "Mouse";
        produto2.preco = 80.00;
        produto2.quantidade = 8;
        produto2.retirarEstoque(15);
        produto2.retirarEstoque(3);
        produto2.mostrarEstoque();
    }
}
