package atividade04;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Celular", 3000.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone Bluetooth", 250.00, 6);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Pippos cachorro quente", 12.50, "30/08/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite", 20.00, "13/04/2027");

        eletronico1.exibirProduto();
        System.out.println();
        eletronico2.exibirProduto();
        System.out.println();
        alimento1.exibirProduto();
        System.out.println();
        alimento2.exibirProduto();
    }
}
