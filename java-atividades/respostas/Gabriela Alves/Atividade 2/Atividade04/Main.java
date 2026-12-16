public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Celular", 2200.00, 24);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz", 30.00, "10/08/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite", 6.50, "15/12/2026");

        System.out.println("=== ELETRÔNICOS ===");
        eletronico1.exibirProduto();
        System.out.println();
        eletronico2.exibirProduto();

        System.out.println("\n=== ALIMENTÍCIOS ===");
        alimento1.exibirProduto();
        System.out.println();
        alimento2.exibirProduto();
    }
}
