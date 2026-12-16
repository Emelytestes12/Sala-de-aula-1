package Atividade04;
public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Fone Bluetooth", 200.00, 6);

        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 30.00, "10/12/2026");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Café 500g", 18.00, "15/08/2026");

        e1.exibirProduto();
        e2.exibirProduto();
        a1.exibirProduto();
        a2.exibirProduto();
    }
}
