public class Main {
    public static void main(String[] args) {
        ProdutoEletronico celular = new ProdutoEletronico("Celular", 2500.00, 12);
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 4800.00, 24);
        
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz 5kg", 28.50, "30/06/2027");
        ProdutoAlimenticio leite = new ProdutoAlimenticio("Leite 1L", 5.80, "15/12/2026");

        System.out.println("=== Produtos Eletrônicos ===");
        celular.exibirProduto();
        notebook.exibirProduto();

        System.out.println("=== Produtos Alimentícios ===");
        arroz.exibirProduto();
        leite.exibirProduto();
    }
}
