public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone", 200.00, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz", 30.00, "10/08/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Café", 18.00, "20/05/2027");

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
