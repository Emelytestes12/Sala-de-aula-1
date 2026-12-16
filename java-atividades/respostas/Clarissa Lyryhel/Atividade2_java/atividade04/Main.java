package atividade04;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Celular", 1800.00, 24);

        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz", 9.00, "10/05/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite", 6.50, "20/12/2026");

        eletronico1.exibirProduto();

        System.out.println();

        eletronico2.exibirProduto();

        System.out.println();

        alimento1.exibirProduto();

        System.out.println();

        alimento2.exibirProduto();
    }
}
