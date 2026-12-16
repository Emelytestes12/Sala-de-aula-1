public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Mouse";
        produto1.preco = 80.00;
        produto1.quantidade = 20;

        Produto produto2 = new Produto();
        produto2.nome = "Teclado";
        produto2.preco = 150.00;
        produto2.quantidade = 15;

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        produto1.adicionarEstoque(10);
        produto1.retirarEstoque(5);

        produto2.adicionarEstoque(5);
        produto2.retirarEstoque(8);

        produto1.retirarEstoque(100);

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();
    }
}