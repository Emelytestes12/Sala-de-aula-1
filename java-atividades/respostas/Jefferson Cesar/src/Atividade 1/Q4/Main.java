public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Teclado", 120.0, 10);
        Produto produto2 = new Produto("Mouse", 60.0, 15);
        Produto produto3 = new Produto("Monitor", 800.0, 5);

        produto1.exibirProduto();
        produto2.aplicarDesconto(10);
        produto2.exibirProduto();
        produto3.exibirProduto();
    }
}
