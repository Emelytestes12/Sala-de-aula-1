public class Main {
    public static void main(String[] args) {
        ProdutoEletronico p1 = new ProdutoEletronico("Notebook", 3000.0, 12);
        ProdutoEletronico p2 = new ProdutoEletronico("Fone de ouvido", 200.0, 6);
        ProdutoAlimenticio p3 = new ProdutoAlimenticio("Chocolate", 10.0, "10/12/2026");
        ProdutoAlimenticio p4 = new ProdutoAlimenticio("Biscoito", 5.5, "20/01/2027");

        p1.exibirProduto();
        System.out.println("Desconto: " + p1.calcularDesconto());
        System.out.println("Preco final: " + (p1.getPreco() - p1.calcularDesconto()));
        System.out.println();

        p2.exibirProduto();
        System.out.println("Desconto: " + p2.calcularDesconto());
        System.out.println("Preco final: " + (p2.getPreco() - p2.calcularDesconto()));
        System.out.println();

        p3.exibirProduto();
        System.out.println("Desconto: " + p3.calcularDesconto());
        System.out.println("Preco final: " + (p3.getPreco() - p3.calcularDesconto()));
        System.out.println();

        p4.exibirProduto();
        System.out.println("Desconto: " + p4.calcularDesconto());
        System.out.println("Preco final: " + (p4.getPreco() - p4.calcularDesconto()));
    }
}
