public class Main {
    public static void main(String[] args) {
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico smartphone = new ProdutoEletronico("Smartphone", 2000.00, 24);
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz 5kg", 25.00, "30/06/2027");
        ProdutoAlimenticio leite = new ProdutoAlimenticio("Leite integral", 6.00, "15/03/2027");

        System.out.println("===== PRODUTOS ELETRÔNICOS (10% de desconto) =====");
        notebook.exibirProduto();
        System.out.println();
        smartphone.exibirProduto();

        System.out.println();
        System.out.println("===== PRODUTOS ALIMENTÍCIOS (5% de desconto) =====");
        arroz.exibirProduto();
        System.out.println();
        leite.exibirProduto();
    }
}
