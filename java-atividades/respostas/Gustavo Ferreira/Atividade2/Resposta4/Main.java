package Resposta4;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3800.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone Bluetooth", 450.00, 6);

        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz Integral 5kg", 28.00, "15/08/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Azeite Extra Virgem", 42.00, "10/03/2027");

        System.out.println("=== Eletrônico 1 ===");
        eletronico1.exibirProduto();

        System.out.println("\n=== Eletrônico 2 ===");
        eletronico2.exibirProduto();

        System.out.println("\n=== Alimentício 1 ===");
        alimento1.exibirProduto();

        System.out.println("\n=== Alimentício 2 ===");
        alimento2.exibirProduto();
    }
}
