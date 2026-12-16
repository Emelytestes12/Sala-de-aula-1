package atividade04_produtos;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Smartphone", 2000.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone de Ouvido", 250.00, 6);
        ProdutoAlimenticio alimenticio1 = new ProdutoAlimenticio("Chocolate", 10.00, "30/06/2027");
        ProdutoAlimenticio alimenticio2 = new ProdutoAlimenticio("Leite Integral", 6.00, "15/03/2027");

        eletronico1.exibirProduto();
        System.out.println("----------------------------");
        eletronico2.exibirProduto();
        System.out.println("----------------------------");
        alimenticio1.exibirProduto();
        System.out.println("----------------------------");
        alimenticio2.exibirProduto();
    }
}
