package Atividade1.Questão4;

public class MainProduto {
     
    public static void main(String[] args) {
        
        Produto produto1 = new Produto("Notebook", 3500.00, 10);
        Produto produto2 = new Produto("Smartphone", 1500.00, 20);
        Produto produto3 = new Produto("Tablet", 800.00, 15);
        
        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();

        System.out.println("Aplicando desconto de 10% no produto 1...");
        produto1.aplicarDesconto(10);
        produto1.exibirProduto();
    }

    
}
