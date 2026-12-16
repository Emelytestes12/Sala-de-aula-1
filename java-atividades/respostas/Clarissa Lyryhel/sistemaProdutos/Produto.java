package sistemaProdutos;
public class Produto {
    String nome;
    double preco;
    int quantidade;
    
    void exibirProduto(){
        System.out.println("nome: " + nome);
        System.out.println("preço: " + preco);
        System.out.println("quantidade: " + quantidade);
        System.out.println("valo total do estoque: " + calcularValorEstoque());
    }
    double calcularValorEstoque(){
        return preco * quantidade;
    }
    void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * percentual / 100);
            System.out.println("\nDesconto de " + percentual 
                               + "% aplicado ao produto " + nome);
        } else {
            System.out.println("Percentual de desconto inválido!");
        }
    }
}