public class Main {
    public static void main(String[] args) {
        ProdutoEletronico televisao = new ProdutoEletronico("Televisão", 2000, 12);
        ProdutoEletronico computador = new ProdutoEletronico("Computador", 3000, 24);
        ProdutoAlimento arroz = new ProdutoAlimento("Arroz", 30, "30/06/2027");
        ProdutoAlimento leite = new ProdutoAlimento("Leite", 6, "15/12/2026");

        televisao.exibirProduto();
        System.out.println();
        computador.exibirProduto();
        System.out.println();
        arroz.exibirProduto();
        System.out.println();
        leite.exibirProduto();
    }
}
