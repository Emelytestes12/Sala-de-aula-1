package sistemaProdutos;
public class Main{
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Celular";
        produto1.preco = 1223.00;
        produto1.quantidade = 5;
        produto1.exibirProduto();
        produto1.aplicarDesconto(10);
        produto1.exibirProduto();
        Produto produto2 = new Produto();
        produto2.nome = "Tablet";
        produto2.preco = 3000.00;
        produto2.quantidade = 3;
        produto2.exibirProduto();
        produto2.aplicarDesconto(15);
        produto2.exibirProduto();
    }
}