public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3000, 12);
        eletronico1.exibirProduto();
        System.out.println();

        ProdutoEletronico eletronico2 = new ProdutoEletronico("Monitor", 800, 12);
        eletronico2.exibirProduto();
        System.out.println();

        ProdutoAlimento alimento1 = new ProdutoAlimento("Arroz", 25, "10/05/2027");
        alimento1.exibirProduto();
        System.out.println();

        ProdutoAlimento alimento2 = new ProdutoAlimento("Feijão", 10, "20/06/2027");
        alimento2.exibirProduto();
        System.out.println();

    }
}
