package Atividade1.Questão12;

public class MainProdutoEstoque {

    public static void main(String[] args) {

        ProdutoEstoque produto1 = new ProdutoEstoque("Notebook", 3500.00, 10);
        ProdutoEstoque produto2 = new ProdutoEstoque("Smartphone", 1500.00, 20);

        System.out.println("------ INFORMAÇÕES INICIAIS DO ESTOQUE------");
        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        produto1.adicionarEstoque(5);
        produto1.retirarEstoque(3);

        produto2.adicionarEstoque(10);
        produto2.retirarEstoque(5);

        System.out.println("\n------ INFORMAÇÕES FINAIS DO ESTOQUE------");
        produto1.mostrarEstoque();
        produto2.mostrarEstoque();

        produto1.retirarEstoque(20); 
    }
    
}
