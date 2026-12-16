package Atividade2.Sistema_Produtos;

public class Main {

    public static void main(String[] args) {

        ProdutoEletronico eletronico1 =
                new ProdutoEletronico("Notebook", 3000, 12);

        ProdutoEletronico eletronico2 =
                new ProdutoEletronico("Celular", 2000, 24);

        ProdutoAlimenticio alimenticio1 =
                new ProdutoAlimenticio("Arroz", 30, "20/12/2026");

        ProdutoAlimenticio alimenticio2 =
                new ProdutoAlimenticio("Leite", 8, "15/12/2026");

        System.out.println("=== PRODUTOS ELETRÔNICOS ===");

        eletronico1.exibirProduto();

        System.out.println();

        eletronico2.exibirProduto();

        System.out.println("\n=== PRODUTOS ALIMENTÍCIOS ===");

        alimenticio1.exibirProduto();

        System.out.println();

        alimenticio2.exibirProduto();
    }
}
