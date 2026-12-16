public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Fone Bluetooth", 250.00, 6);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 28.90, "15/11/2027");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Biscoito", 4.50, "30/06/2027");

        e1.exibirProduto();
        System.out.println();
        e2.exibirProduto();
        System.out.println();
        a1.exibirProduto();
        System.out.println();
        a2.exibirProduto();
    }
}
