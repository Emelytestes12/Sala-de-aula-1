public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Notebook Dell", 4500.00, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Fone Bluetooth", 300.00, 6);

        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Café Torrado 500g", 20.00, "15/10/2027");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Azeite Extra Virgem", 45.00, "20/08/2027");

        e1.exibirProduto();
        e2.exibirProduto();
        a1.exibirProduto();
        a2.exibirProduto();
    }
}