public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Caderno", 25.0, 20);
        Produto produto2 = new Produto("Caneta", 3.5, 50);

        produto1.adicionarEstoque(10);
        produto1.retirarEstoque(5);

        produto2.adicionarEstoque(20);
        produto2.retirarEstoque(15);

        produto1.mostrarEstoque();
        produto2.mostrarEstoque();
    }
}
