public class Atividade04 {

    static class Produto {
        String nome;
        double preco;
        int quantidade;

        Produto(String nome, double preco, int quantidade) {
            this.nome = nome;
            this.preco = preco;
            this.quantidade = quantidade;
        }

        double calcularValorEstoque() {
            return preco * quantidade;
        }

        void aplicarDesconto(double percentual) {
            if (percentual >= 0 && percentual <= 100) {
                preco = preco - (preco * percentual / 100);
                System.out.println("Desconto aplicado!");
            } else {
                System.out.println("Percentual inválido!");
            }
        }

        void exibirProduto() {
            System.out.println("Produto: " + nome);
            System.out.println("Preço: R$ " + preco);
            System.out.println("Quantidade: " + quantidade);
            System.out.println("Valor total do estoque: R$ " + calcularValorEstoque());
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Produto produto1 = new Produto("Notebook", 3000, 5);
        Produto produto2 = new Produto("Mouse", 80, 10);
        Produto produto3 = new Produto("Teclado", 150, 8);

        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();

        System.out.println("Aplicando desconto no notebook:");

        produto1.aplicarDesconto(10);

        produto1.exibirProduto();
    }
}