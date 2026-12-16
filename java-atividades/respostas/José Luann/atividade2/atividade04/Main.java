public class Main {
    public static void main(String[] args) {
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico fone = new ProdutoEletronico("Fone Bluetooth", 250.00, 6);
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz 5kg", 30.00, "10/12/2027");
        ProdutoAlimenticio leite = new ProdutoAlimenticio("Leite 1L", 6.50, "15/03/2027");

        notebook.exibirProduto();
        System.out.println();
        fone.exibirProduto();
        System.out.println();
        arroz.exibirProduto();
        System.out.println();
        leite.exibirProduto();
    }
}
