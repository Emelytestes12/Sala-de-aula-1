package Produto;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.codigo = 101;
        produto1.nome = "Notebook";
        produto1.preco = 4000.00;
        produto1.quantidade = 10;
        produto1.exibirInformacoes();
        produto1.calcularValorEstoque();
    }
}
