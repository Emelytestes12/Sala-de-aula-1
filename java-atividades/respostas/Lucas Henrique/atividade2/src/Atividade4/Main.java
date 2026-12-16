package Atividade4;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 4000.00, 12);
        eletronico1.exibirProduto();
        System.out.println();

        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone de ouvido", 300.00, 6);
        eletronico2.exibirProduto();
        System.out.println();

        ProdutoAlimenticio alimenticio1 = new ProdutoAlimenticio("Arroz 5kg", 30.00, "10/05/2027");
        alimenticio1.exibirProduto();
        System.out.println();

        ProdutoAlimenticio alimenticio2 = new ProdutoAlimenticio("Cafe 500g", 20.00, "15/03/2027");
        alimenticio2.exibirProduto();
    }
}
